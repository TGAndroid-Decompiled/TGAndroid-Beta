package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class sbd extends pbd {
    @Override
    public final String getName() {
        return "walletOnchainGiftActionDelist";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1710739570);
    }
}
