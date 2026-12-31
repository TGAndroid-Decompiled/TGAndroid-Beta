package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class jie extends TLMethod {
    private int flags;
    public boolean missing_balance;
    public String offset;
    public h4c peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return trd.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "payments.getStarsSubscriptions";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(52761285);
        int flag = TLObject.setFlag(this.flags, 1, this.missing_balance);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.offset);
    }
}
