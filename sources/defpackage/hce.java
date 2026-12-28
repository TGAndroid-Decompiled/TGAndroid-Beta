package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class hce extends TLMethod {
    public long amount;
    private int flags;
    public boolean stake_all;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (1050820527 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (hjd) TLObject.TLdeserialize("walletStakingPrepared", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "wallet.stake";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(840788815);
        int flag = TLObject.setFlag(this.flags, 1, this.stake_all);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.amount);
    }
}
