package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class cgc extends bgc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = (inputSerializedData.readInt32(z) & (-33)) | 16;
        this.flags = readInt32;
        this.only_new_subscribers = TLObject.hasFlag(readInt32, 1);
        this.refunded = TLObject.hasFlag(this.flags, 4);
        this.channel_id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.additional_peers_count = inputSerializedData.readInt32(z);
        }
        this.launch_msg_id = inputSerializedData.readInt32(z);
        this.winners_count = inputSerializedData.readInt32(z);
        this.unclaimed_count = inputSerializedData.readInt32(z);
        this.winners = Vector.deserializeLong(inputSerializedData, z);
        this.months = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.prize_description = inputSerializedData.readString(z);
        }
        this.until_date = inputSerializedData.readInt32(z);
    }
}
