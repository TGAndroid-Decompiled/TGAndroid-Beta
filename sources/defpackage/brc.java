package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class brc extends vqc {
    @Override
    public final String getName() {
        return "starsTransactionPeerPlayMarket";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2069236235);
    }
}
