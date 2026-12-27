package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class d5c extends b5c {
    public String slug;

    @Override
    public final String getName() {
        return "inputStarGiftAuctionSlug";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.slug = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2058715912);
        outputSerializedData.writeString(this.slug);
    }
}
