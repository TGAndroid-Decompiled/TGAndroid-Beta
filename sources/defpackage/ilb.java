package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public final class ilb extends hlb {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-65);
        this.flags = readInt32;
        this.gift = TLObject.hasFlag(readInt32, 2);
        this.giveaway = TLObject.hasFlag(this.flags, 4);
        this.unclaimed = TLObject.hasFlag(this.flags, 8);
        this.id = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.user_id = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.giveaway_msg_id = inputSerializedData.readInt32(z);
        }
        this.date = inputSerializedData.readInt32(z);
        this.expires = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.used_gift_slug = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.multiplier = inputSerializedData.readInt32(z);
        }
    }
}
