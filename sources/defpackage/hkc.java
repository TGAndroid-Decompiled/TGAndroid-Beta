package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class hkc extends TLObject {
    public static final int a = 0;
    public String author;
    public String description;
    private int flags;
    public long photo_id;
    public int published_date;
    public String title;
    public String url;
    public long webpage_id;

    @Override
    public final String getName() {
        return "pageRelatedArticle";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.url = inputSerializedData.readString(z);
        this.webpage_id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.title = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.description = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.photo_id = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.author = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.published_date = inputSerializedData.readInt32(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1282352120);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeString(this.url);
        outputSerializedData.writeInt64(this.webpage_id);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.title);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.description);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt64(this.photo_id);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.author);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeInt32(this.published_date);
        }
    }
}
