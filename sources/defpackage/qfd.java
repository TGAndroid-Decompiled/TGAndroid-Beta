package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class qfd extends ofd {
    @Override
    public final String getName() {
        return "payments.starGiftCollectionsNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1598402793);
    }
}
