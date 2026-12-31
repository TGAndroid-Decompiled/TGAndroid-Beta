package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class m1e extends TLMethod {
    public w7c bot;
    public long hash;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return upd.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "bots.getProfileWidgetPublicData";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1923143539);
        this.bot.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.hash);
    }
}
