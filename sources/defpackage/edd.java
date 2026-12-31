package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class edd extends tcd {
    public static final int constructor = -392411726;
    public int duration;
    public String embed_type;
    public boolean has_large_media;

    @Override
    public String getName() {
        return "webPage";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.has_large_media = TLObject.hasFlag(readInt32, 8192);
        this.video_cover_photo = TLObject.hasFlag(this.flags, 16384);
        this.id = inputSerializedData.readInt64(z);
        this.url = inputSerializedData.readString(z);
        this.display_url = inputSerializedData.readString(z);
        this.hash = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.type = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.site_name = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.title = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.description = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.embed_url = inputSerializedData.readString(z);
            this.embed_type = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.embed_width = inputSerializedData.readInt32(z);
            this.embed_height = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            this.duration = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.author = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            this.document = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            this.cached_page = vjc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 4096)) {
            this.attributes = Vector.deserialize(inputSerializedData, new ddd((byte) 0), z);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-392411726);
        int flag = TLObject.setFlag(this.flags, 8192, this.has_large_media);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 16384, this.video_cover_photo);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeInt64(this.id);
        outputSerializedData.writeString(this.url);
        outputSerializedData.writeString(this.display_url);
        outputSerializedData.writeInt32(this.hash);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.type);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.site_name);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.title);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.description);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.photo.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            outputSerializedData.writeString(this.embed_url);
            outputSerializedData.writeString(this.embed_type);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            outputSerializedData.writeInt32(this.embed_width);
            outputSerializedData.writeInt32(this.embed_height);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            outputSerializedData.writeInt32(this.duration);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            outputSerializedData.writeString(this.author);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            this.document.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            this.cached_page.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4096)) {
            Vector.serialize(outputSerializedData, this.attributes);
        }
    }
}
