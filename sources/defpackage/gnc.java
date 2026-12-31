package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class gnc extends dnc {
    @Override
    public final String getName() {
        return "peerColorCollectible";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.collectible_id = inputSerializedData.readInt64(z);
        this.gift_emoji_id = inputSerializedData.readInt64(z);
        this.background_emoji_id = inputSerializedData.readInt64(z);
        this.accent_color = inputSerializedData.readInt32(z);
        this.colors = Vector.deserializeInt(inputSerializedData, z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.dark_accent_color = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.dark_colors = Vector.deserializeInt(inputSerializedData, z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1178573926);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeInt64(this.collectible_id);
        outputSerializedData.writeInt64(this.gift_emoji_id);
        outputSerializedData.writeInt64(this.background_emoji_id);
        outputSerializedData.writeInt32(this.accent_color);
        Vector.serializeInt(outputSerializedData, this.colors);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.dark_accent_color);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serializeInt(outputSerializedData, this.dark_colors);
        }
    }
}
