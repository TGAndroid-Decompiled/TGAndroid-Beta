package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class iwb extends gwb {
    @Override
    public final String getName() {
        return "emojiGroupGreeting";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.title = inputSerializedData.readString(z);
        this.icon_emoji_id = inputSerializedData.readInt64(z);
        this.emoticons = Vector.deserializeString(inputSerializedData, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2133693241);
        outputSerializedData.writeString(this.title);
        outputSerializedData.writeInt64(this.icon_emoji_id);
        Vector.serializeString(outputSerializedData, this.emoticons);
    }
}
