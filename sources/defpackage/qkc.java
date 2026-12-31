package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public class qkc extends wjc {
    public String author;
    public long author_photo_id;
    public ArrayList<wjc> blocks = new ArrayList<>();
    public int date;
    public String url;
    public long webpage_id;

    @Override
    public final String getName() {
        return "pageBlockEmbedPost";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.url = inputSerializedData.readString(z);
        this.webpage_id = inputSerializedData.readInt64(z);
        this.author_photo_id = inputSerializedData.readInt64(z);
        this.author = inputSerializedData.readString(z);
        this.date = inputSerializedData.readInt32(z);
        this.blocks = Vector.deserialize(inputSerializedData, new une((byte) 14), z);
        this.caption = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-229005301);
        outputSerializedData.writeString(this.url);
        outputSerializedData.writeInt64(this.webpage_id);
        outputSerializedData.writeInt64(this.author_photo_id);
        outputSerializedData.writeString(this.author);
        outputSerializedData.writeInt32(this.date);
        Vector.serialize(outputSerializedData, this.blocks);
        this.caption.serializeToStream(outputSerializedData);
    }
}
