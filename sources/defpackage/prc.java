package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.tl.TL_stars;
public final class prc extends hrc {
    public TL_stars.StarGift stargift;

    @Override
    public final String getName() {
        return "shareThemeGift";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.stargift = TL_stars.StarGift.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-336796051);
        this.stargift.serializeToStream(outputSerializedData);
    }
}
