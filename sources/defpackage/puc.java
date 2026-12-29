package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class puc extends TLObject {
    public int album_id;
    private int flags;
    public TLRPC.Photo icon_photo;
    public TLRPC.Document icon_video;
    public String title;

    public static puc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-1826262950 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (puc) TLObject.TLdeserialize("storyAlbum", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "storyAlbum";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.album_id = inputSerializedData.readInt32(z);
        this.title = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.icon_photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.icon_video = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-1826262950);
        int i = this.flags;
        boolean z2 = false;
        if (this.icon_photo != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        if (this.icon_video != null) {
            z2 = true;
        }
        int flag2 = TLObject.setFlag(flag, 2, z2);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeInt32(this.album_id);
        outputSerializedData.writeString(this.title);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.icon_photo.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.icon_video.serializeToStream(outputSerializedData);
        }
    }
}
