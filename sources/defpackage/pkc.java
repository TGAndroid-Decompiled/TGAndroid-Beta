package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public class pkc extends wjc {
    public boolean allow_scrolling;
    public int flags;
    public boolean full_width;
    public int h;
    public String html;
    public long poster_photo_id;
    public String url;
    public int w;

    @Override
    public final String getName() {
        return "pageBlockEmbed";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.full_width = TLObject.hasFlag(readInt32, 1);
        this.allow_scrolling = TLObject.hasFlag(this.flags, 8);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.url = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.html = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.poster_photo_id = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
        }
        this.caption = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1468953147);
        int flag = TLObject.setFlag(this.flags, 1, this.full_width);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 8, this.allow_scrolling);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.url);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.html);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeInt64(this.poster_photo_id);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
        }
        this.caption.serializeToStream(outputSerializedData);
    }
}
