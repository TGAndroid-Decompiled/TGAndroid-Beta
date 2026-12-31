package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class u7c extends r7c {
    public String slug;

    @Override
    public final String getName() {
        return "inputThemeSlug";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.slug = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-175567375);
        outputSerializedData.writeString(this.slug);
    }
}
