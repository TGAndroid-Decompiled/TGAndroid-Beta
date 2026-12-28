package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class mad extends lad {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-9);
        this.flags = readInt32;
        this.gallery = TLObject.hasFlag(readInt32, 1);
        this.query_id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.next_offset = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.switch_pm = n1c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.results = Vector.deserialize(inputSerializedData, new wbe((byte) 22), z);
        this.cache_time = inputSerializedData.readInt32(z);
        this.users = Vector.deserialize(inputSerializedData, new wbe((byte) 6), z);
    }
}
