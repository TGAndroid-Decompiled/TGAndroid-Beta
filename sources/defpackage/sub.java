package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class sub extends mub {
    public oac new_stickerset;
    public oac prev_stickerset;

    @Override
    public final String getName() {
        return "channelAdminLogEventActionChangeEmojiStickerSet";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.prev_stickerset = oac.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.new_stickerset = oac.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1188577451);
        this.prev_stickerset.serializeToStream(outputSerializedData);
        this.new_stickerset.serializeToStream(outputSerializedData);
    }
}
