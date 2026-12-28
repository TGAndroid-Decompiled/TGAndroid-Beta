package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class dpd extends TLMethod {
    public b9c bot;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return ezc.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "bots.allowSendMessage";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-248323089);
        this.bot.serializeToStream(outputSerializedData);
    }
}
