package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class noe extends TLMethod {
    public long amount;
    private int flags;
    public boolean withdraw_all;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (1050820527 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (dvd) TLObject.TLdeserialize("walletStakingPrepared", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "wallet.unstake";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-194034900);
        int flag = TLObject.setFlag(this.flags, 1, this.withdraw_all);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.amount);
    }
}
