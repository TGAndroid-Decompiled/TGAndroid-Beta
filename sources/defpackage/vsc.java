package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class vsc extends usc {
    public ArrayList<hsb> bid_levels;
    public int current_round;
    public int end_date;
    public int gifts_left;
    public int last_gift_num;
    public long min_bid_amount;
    public int next_round_at;
    public ArrayList<ssc> rounds;
    public int start_date;
    public ArrayList<Long> top_bidders;
    public int total_rounds;
    public int version;

    @Override
    public final String getName() {
        return "starGiftAuctionState";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.version = inputSerializedData.readInt32(z);
        this.start_date = inputSerializedData.readInt32(z);
        this.end_date = inputSerializedData.readInt32(z);
        this.min_bid_amount = inputSerializedData.readInt64(z);
        this.bid_levels = Vector.deserialize(inputSerializedData, new xrb((byte) 26), z);
        this.top_bidders = Vector.deserializeLong(inputSerializedData, z);
        this.next_round_at = inputSerializedData.readInt32(z);
        this.last_gift_num = inputSerializedData.readInt32(z);
        this.gifts_left = inputSerializedData.readInt32(z);
        this.current_round = inputSerializedData.readInt32(z);
        this.total_rounds = inputSerializedData.readInt32(z);
        this.rounds = Vector.deserialize(inputSerializedData, new xrb((byte) 27), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1998212710);
        outputSerializedData.writeInt32(this.version);
        outputSerializedData.writeInt32(this.start_date);
        outputSerializedData.writeInt32(this.end_date);
        outputSerializedData.writeInt64(this.min_bid_amount);
        Vector.serialize(outputSerializedData, this.bid_levels);
        Vector.serializeLong(outputSerializedData, this.top_bidders);
        outputSerializedData.writeInt32(this.next_round_at);
        outputSerializedData.writeInt32(this.last_gift_num);
        outputSerializedData.writeInt32(this.gifts_left);
        outputSerializedData.writeInt32(this.current_round);
        outputSerializedData.writeInt32(this.total_rounds);
        Vector.serialize(outputSerializedData, this.rounds);
    }
}
