package defpackage;

import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
public enum pgc implements TLEnum {
    walletStakingActionDeposit(1438248251),
    walletStakingActionWithdraw(253279603),
    walletStakingActionWithdrawPending(887385256);
    
    private final int constructor;

    pgc(int i) {
        this.constructor = i;
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
