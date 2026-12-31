package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public class hlb extends glb {
    int flags;

    @Override
    public final String getName() {
        return "boost";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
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
        if (TLObject.hasFlag(this.flags, 64)) {
            this.stars = inputSerializedData.readInt64(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1262359766);
        int flag = TLObject.setFlag(this.flags, 2, this.gift);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.giveaway);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 8, this.unclaimed);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        outputSerializedData.writeString(this.id);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt64(this.user_id);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.giveaway_msg_id);
        }
        outputSerializedData.writeInt32(this.date);
        outputSerializedData.writeInt32(this.expires);
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeString(this.used_gift_slug);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            outputSerializedData.writeInt32(this.multiplier);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            outputSerializedData.writeInt64(this.stars);
        }
    }
}
