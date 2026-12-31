package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLParseException;
public class icd extends dcd {
    public zbd action;

    @Override
    public final String getName() {
        return "walletTransactionPeerStaking";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        zbd zbdVar;
        int readInt32 = inputSerializedData.readInt32(z);
        if (readInt32 != 253279603) {
            if (readInt32 != 887385256) {
                if (readInt32 != 1438248251) {
                    zbdVar = null;
                } else {
                    zbdVar = zbd.walletStakingActionDeposit;
                }
            } else {
                zbdVar = zbd.walletStakingActionWithdrawPending;
            }
        } else {
            zbdVar = zbd.walletStakingActionWithdraw;
        }
        if (zbdVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "WalletStakingAction", readInt32, z);
        }
        this.action = zbdVar;
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1619557385);
        this.action.serializeToStream(outputSerializedData);
    }
}
