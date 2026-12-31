package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class t7d extends a2d {
    public rwb emoji_status;
    public long user_id;

    @Override
    public final String getName() {
        return "updateUserEmojiStatus";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.user_id = inputSerializedData.readInt64(z);
        this.emoji_status = rwb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(674706841);
        outputSerializedData.writeInt64(this.user_id);
        this.emoji_status.serializeToStream(outputSerializedData);
    }
}
