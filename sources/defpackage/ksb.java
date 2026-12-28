package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class ksb extends esb {
    public x7c new_stickerset;
    public x7c prev_stickerset;

    @Override
    public final String getName() {
        return "channelAdminLogEventActionChangeEmojiStickerSet";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.prev_stickerset = x7c.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.new_stickerset = x7c.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1188577451);
        this.prev_stickerset.serializeToStream(outputSerializedData);
        this.new_stickerset.serializeToStream(outputSerializedData);
    }
}
