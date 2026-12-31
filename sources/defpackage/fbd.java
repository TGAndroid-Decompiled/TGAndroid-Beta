package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class fbd extends dbd {
    public long emoji_id;

    @Override
    public final String getName() {
        return "videoSizeEmojiMarkup";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.emoji_id = inputSerializedData.readInt64(z);
        this.background_colors = Vector.deserializeInt(inputSerializedData, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-128171716);
        outputSerializedData.writeInt64(this.emoji_id);
        Vector.serializeInt(outputSerializedData, this.background_colors);
    }
}
