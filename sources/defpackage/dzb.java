package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class dzb extends azb {
    @Override
    public final String getName() {
        return "emojiGroupPremium";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.title = inputSerializedData.readString(z);
        this.icon_emoji_id = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(154914612);
        outputSerializedData.writeString(this.title);
        outputSerializedData.writeInt64(this.icon_emoji_id);
    }
}
