package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class twb extends rwb {
    public int center_color;
    public long collectible_id;
    public long document_id;
    public int edge_color;
    public int flags;
    public int pattern_color;
    public long pattern_document_id;
    public String slug;
    public int text_color;
    public String title;

    @Override
    public final String getName() {
        return "emojiStatusCollectible";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.collectible_id = inputSerializedData.readInt64(z);
        this.document_id = inputSerializedData.readInt64(z);
        this.title = inputSerializedData.readString(z);
        this.slug = inputSerializedData.readString(z);
        this.pattern_document_id = inputSerializedData.readInt64(z);
        this.center_color = inputSerializedData.readInt32(z);
        this.edge_color = inputSerializedData.readInt32(z);
        this.pattern_color = inputSerializedData.readInt32(z);
        this.text_color = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.until = inputSerializedData.readInt32(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1904500795);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeInt64(this.collectible_id);
        outputSerializedData.writeInt64(this.document_id);
        outputSerializedData.writeString(this.title);
        outputSerializedData.writeString(this.slug);
        outputSerializedData.writeInt64(this.pattern_document_id);
        outputSerializedData.writeInt32(this.center_color);
        outputSerializedData.writeInt32(this.edge_color);
        outputSerializedData.writeInt32(this.pattern_color);
        outputSerializedData.writeInt32(this.text_color);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.until);
        }
    }
}
