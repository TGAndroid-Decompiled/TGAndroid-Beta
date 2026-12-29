package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class vrb extends srb {
    public String tone;

    @Override
    public final String getName() {
        return "aiComposeToneDefault";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.tone = inputSerializedData.readString(z);
        this.emoji_id = inputSerializedData.readInt64(z);
        this.title = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1683135468);
        outputSerializedData.writeString(this.tone);
        outputSerializedData.writeInt64(this.emoji_id);
        outputSerializedData.writeString(this.title);
    }
}
