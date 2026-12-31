package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class qbd extends pbd {
    @Override
    public final String getName() {
        return "walletOnchainGiftActionBuy";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-114117331);
    }
}
