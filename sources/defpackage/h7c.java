package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class h7c extends f7c {
    public String slug;

    @Override
    public final String getName() {
        return "inputSavedStarGiftSlug";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.slug = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(545636920);
        outputSerializedData.writeString(this.slug);
    }
}
