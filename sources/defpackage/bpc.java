package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class bpc extends TLObject {
    public static final int a = 0;
    public String additional_info;
    public String button_text;
    public boolean can_report;
    public TLRPC.PeerColor color;
    public ArrayList<TLRPC.MessageEntity> entities;
    private int flags;
    public int max_display_duration;
    public TLRPC.MessageMedia media;
    public String message;
    public int min_display_duration;
    public TLRPC.Photo photo;
    public byte[] random_id;
    public boolean recommended;
    public String sponsor_info;
    public String title;
    public String url;

    @Override
    public final String getName() {
        return "sponsoredMessage";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.recommended = TLObject.hasFlag(readInt32, 32);
        this.can_report = TLObject.hasFlag(this.flags, 4096);
        this.random_id = inputSerializedData.readByteArray(z);
        this.url = inputSerializedData.readString(z);
        this.title = inputSerializedData.readString(z);
        this.message = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.entities = Vector.deserialize(inputSerializedData, new j57((byte) 28), z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 16384)) {
            this.media = TLRPC.MessageMedia.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 8192)) {
            this.color = TLRPC.PeerColor.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.button_text = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 128)) {
            this.sponsor_info = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.additional_info = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            this.min_display_duration = inputSerializedData.readInt32(z);
            this.max_display_duration = inputSerializedData.readInt32(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2109703795);
        int flag = TLObject.setFlag(this.flags, 32, this.recommended);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4096, this.can_report);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeByteArray(this.random_id);
        outputSerializedData.writeString(this.url);
        outputSerializedData.writeString(this.title);
        outputSerializedData.writeString(this.message);
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serialize(outputSerializedData, this.entities);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.photo.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 16384)) {
            this.media.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 8192)) {
            this.color.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeString(this.button_text);
        if (TLObject.hasFlag(this.flags, 128)) {
            outputSerializedData.writeString(this.sponsor_info);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            outputSerializedData.writeString(this.additional_info);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            outputSerializedData.writeInt32(this.min_display_duration);
            outputSerializedData.writeInt32(this.max_display_duration);
        }
    }
}
