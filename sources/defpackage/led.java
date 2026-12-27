package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class led extends TLMethod {
    public long amount;
    public int flags;
    public b4c password;
    public TLRPC.InputPeer peer;
    public boolean ton;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (497778871 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (cpc) TLObject.TLdeserialize("payments.starsRevenueWithdrawalUrl", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "payments.getStarsRevenueWithdrawalUrl";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(607378578);
        int flag = TLObject.setFlag(this.flags, 1, this.ton);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt64(this.amount);
        }
        this.password.serializeToStream(outputSerializedData);
    }
}
