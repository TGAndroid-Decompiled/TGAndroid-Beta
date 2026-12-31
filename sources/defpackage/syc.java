package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class syc extends lyc {
    @Override
    public final String getName() {
        return "starsTransactionPeerPremiumBot";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(621656824);
    }
}
