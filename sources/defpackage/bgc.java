package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public class bgc extends mfc {
    public int additional_peers_count;
    public long channel_id;
    public int launch_msg_id;
    public int months;
    public boolean only_new_subscribers;
    public String prize_description;
    public boolean refunded;
    public long stars;
    public int unclaimed_count;
    public int until_date;
    public ArrayList<Long> winners = new ArrayList<>();
    public int winners_count;

    @Override
    public final String getName() {
        return "messageMediaGiveawayResults";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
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
        if (TLObject.hasFlag(this.flags, 16)) {
            this.months = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.stars = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.prize_description = inputSerializedData.readString(z);
        }
        this.until_date = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-827703647);
        int flag = TLObject.setFlag(this.flags, 1, this.only_new_subscribers);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.refunded);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeInt64(this.channel_id);
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt32(this.additional_peers_count);
        }
        outputSerializedData.writeInt32(this.launch_msg_id);
        outputSerializedData.writeInt32(this.winners_count);
        outputSerializedData.writeInt32(this.unclaimed_count);
        Vector.serializeLong(outputSerializedData, this.winners);
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeInt32(this.months);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            outputSerializedData.writeInt64(this.stars);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.prize_description);
        }
        outputSerializedData.writeInt32(this.until_date);
    }
}
