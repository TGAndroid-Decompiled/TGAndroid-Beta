package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class qtc extends ntc {
    @Override
    public final String getName() {
        return "starsTransactionPeerAds";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1617438738);
    }
}
