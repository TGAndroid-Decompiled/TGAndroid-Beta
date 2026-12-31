package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.Vector;
public final class rkc extends qkc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.url = inputSerializedData.readString(z);
        this.webpage_id = inputSerializedData.readInt64(z);
        this.author_photo_id = inputSerializedData.readInt64(z);
        this.author = inputSerializedData.readString(z);
        this.date = inputSerializedData.readInt32(z);
        this.blocks = Vector.deserialize(inputSerializedData, new une((byte) 14), z);
        this.caption = qbi.a(urc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z));
    }
}
