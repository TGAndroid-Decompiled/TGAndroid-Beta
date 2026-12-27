package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_wallet;
public final class ekd extends TLMethod {
    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_wallet.walletStakingInfo.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "wallet.getStakingInfo";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1487040261);
    }
}
