package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class dec extends ibc {
    public boolean accepted;
    public boolean buyer;
    public long buyer_refund;
    public boolean cancelled;
    public boolean cancelling;
    public boolean declined;
    public boolean expired;
    public int expires_at;
    public int fee_bps;
    public long fine;
    public TL_stars.StarGift gift;
    public String offer_address;
    public long offer_id;
    public boolean settled;

    @Override
    public final String getName() {
        return "messageActionStarGiftOnchainOffer";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.accepted = TLObject.hasFlag(readInt32, 1);
        this.declined = TLObject.hasFlag(this.flags, 2);
        this.cancelled = TLObject.hasFlag(this.flags, 4);
        this.expired = TLObject.hasFlag(this.flags, 8);
        this.settled = TLObject.hasFlag(this.flags, 64);
        this.buyer = TLObject.hasFlag(this.flags, 128);
        this.cancelling = TLObject.hasFlag(this.flags, 256);
        this.offer_id = inputSerializedData.readInt64(z);
        this.gift = TL_stars.StarGift.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.amount = inputSerializedData.readInt64(z);
        this.fee_bps = inputSerializedData.readInt32(z);
        this.expires_at = inputSerializedData.readInt32(z);
        this.offer_address = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.buyer_refund = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.fine = inputSerializedData.readInt64(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1145726312);
        int flag = TLObject.setFlag(this.flags, 1, this.accepted);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.declined);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.cancelled);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.expired);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 64, this.settled);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 128, this.buyer);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 256, this.cancelling);
        this.flags = flag7;
        outputSerializedData.writeInt32(flag7);
        outputSerializedData.writeInt64(this.offer_id);
        this.gift.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.amount);
        outputSerializedData.writeInt32(this.fee_bps);
        outputSerializedData.writeInt32(this.expires_at);
        outputSerializedData.writeString(this.offer_address);
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeInt64(this.buyer_refund);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            outputSerializedData.writeInt64(this.fine);
        }
    }
}
