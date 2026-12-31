package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class p1e extends TLMethod {
    public w7c bot;
    public String custom_method;
    public nub params;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return nub.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "bots.invokeWebViewCustomMethod";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(142591463);
        this.bot.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.custom_method);
        this.params.serializeToStream(outputSerializedData);
    }
}
