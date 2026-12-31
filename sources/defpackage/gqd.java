package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public class gqd extends eqd {
    public static final int constructor = -512366993;
    public int activated_count;
    public int finish_date;
    public int flags;
    public String gift_code_slug;
    public boolean refunded;
    public long stars_prize;
    public int start_date;
    public boolean winner;
    public int winners_count;

    @Override
    public String getName() {
        return "payments.giveawayInfoResults";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.winner = TLObject.hasFlag(readInt32, 1);
        this.refunded = TLObject.hasFlag(this.flags, 2);
        this.start_date = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.gift_code_slug = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.stars_prize = inputSerializedData.readInt64(z);
        }
        this.finish_date = inputSerializedData.readInt32(z);
        this.winners_count = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.activated_count = inputSerializedData.readInt32(z);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-512366993);
        int flag = TLObject.setFlag(this.flags, 1, this.winner);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.refunded);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeInt32(this.start_date);
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.gift_code_slug);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeInt64(this.stars_prize);
        }
        outputSerializedData.writeInt32(this.finish_date);
        outputSerializedData.writeInt32(this.winners_count);
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.activated_count);
        }
    }
}
