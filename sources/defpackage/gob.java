package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class gob extends tnb {
    public q6c new_stickerset;
    public q6c prev_stickerset;

    @Override
    public final String getName() {
        return "channelAdminLogEventActionChangeStickerSet";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.prev_stickerset = q6c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.new_stickerset = q6c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1312568665);
        this.prev_stickerset.serializeToStream(outputSerializedData);
        this.new_stickerset.serializeToStream(outputSerializedData);
    }
}
