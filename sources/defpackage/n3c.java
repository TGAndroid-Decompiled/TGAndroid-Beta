package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class n3c extends v2c {
    @Override
    public final String getName() {
        return "inputMediaUploadedDocument";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.nosound_video = TLObject.hasFlag(readInt32, 8);
        this.force_file = TLObject.hasFlag(this.flags, 16);
        this.spoiler = TLObject.hasFlag(this.flags, 32);
        this.file = k1c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.thumb = k1c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.mime_type = inputSerializedData.readString(z);
        this.attributes = Vector.deserialize(inputSerializedData, new une((byte) 7), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.stickers = Vector.deserialize(inputSerializedData, new nkb((byte) 15), z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.video_cover = w4c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            this.video_timestamp = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.ttl_seconds = inputSerializedData.readInt32(z);
        }
        this.live_photo = TLObject.hasFlag(this.flags, 256);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(58495792);
        int flag = TLObject.setFlag(this.flags, 8, this.nosound_video);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 16, this.force_file);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 32, this.spoiler);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 256, this.live_photo);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        this.file.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.thumb.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeString(this.mime_type);
        Vector.serialize(outputSerializedData, this.attributes);
        if (TLObject.hasFlag(this.flags, 1)) {
            Vector.serialize(outputSerializedData, this.stickers);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.video_cover.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            outputSerializedData.writeInt32(this.video_timestamp);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.ttl_seconds);
        }
    }
}
