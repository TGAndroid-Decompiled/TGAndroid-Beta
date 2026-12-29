package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class vdc extends mdc {
    public String slug;

    @Override
    public final String getName() {
        return "mediaAreaStarGift";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.coordinates = ndc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.slug = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1468491885);
        this.coordinates.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.slug);
    }
}
