package defpackage;

import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
public enum t4d implements TLEnum {
    walletStakingActionDeposit(1438248251),
    walletStakingActionWithdraw(253279603),
    walletStakingActionWithdrawPending(887385256);
    
    private final int constructor;

    t4d(int i) {
        this.constructor = i;
    }

    @Override
    public final boolean is(TLObject tLObject) {
        return mob.d(this, tLObject);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
