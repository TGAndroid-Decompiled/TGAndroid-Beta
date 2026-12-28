package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class v1c extends r1c {
    public String slug;

    @Override
    public final String getName() {
        return "inputAiComposeToneSlug";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.slug = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(530584407);
        outputSerializedData.writeString(this.slug);
    }
}
