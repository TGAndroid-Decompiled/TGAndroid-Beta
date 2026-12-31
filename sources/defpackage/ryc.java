package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class ryc extends lyc {
    @Override
    public final String getName() {
        return "starsTransactionPeerPlayMarket";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2069236235);
    }
}
