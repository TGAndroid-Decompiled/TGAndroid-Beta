package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class p0c extends m0c {
    public String slug;

    @Override
    public final String getName() {
        return "inputChatThemeUniqueGift";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.slug = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2014978076);
        outputSerializedData.writeString(this.slug);
    }
}
