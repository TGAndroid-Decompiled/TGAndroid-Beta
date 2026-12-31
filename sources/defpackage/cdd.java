package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class cdd extends ucd {
    public fwc gift;

    @Override
    public final String getName() {
        return "webPageAttributeUniqueStarGift";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.gift = fwc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-814781000);
        this.gift.serializeToStream(outputSerializedData);
    }
}
