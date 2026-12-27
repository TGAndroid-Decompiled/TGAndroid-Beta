package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mxc extends TLMethod {
    public TLRPC.InputUser bot;
    public long hash;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return unc.a(inputSerializedData, i, z);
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
