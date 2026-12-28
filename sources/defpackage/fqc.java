package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class fqc extends cqc {
    @Override
    public final String getName() {
        return "starGiftAuctionStateNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-30197422);
    }
}
