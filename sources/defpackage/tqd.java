package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class tqd extends sqd {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z) & (-9);
        this.count = inputSerializedData.readInt32(z);
        this.gifts = Vector.deserialize(inputSerializedData, new ppd((byte) 7), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.next_offset = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.attributes = Vector.deserialize(inputSerializedData, new une((byte) 18), z);
            this.attributes_hash = inputSerializedData.readInt64(z);
        }
        this.chats = Vector.deserialize(inputSerializedData, new zgc((byte) 27), z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.counters = Vector.deserialize(inputSerializedData, new ppd((byte) 8), z);
        }
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
    }
}
