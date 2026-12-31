package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class ixc extends TLObject {
    public int acquired_count;
    public long bid_amount;
    public int bid_date;
    private int flags;
    public long min_bid_amount;
    public bnc peer;
    public boolean returned;

    public static ixc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (787403204 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (ixc) TLObject.TLdeserialize("starGiftAuctionUserState", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "starGiftAuctionUserState";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.returned = TLObject.hasFlag(readInt32, 2);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.bid_amount = inputSerializedData.readInt64(z);
            this.bid_date = inputSerializedData.readInt32(z);
            this.min_bid_amount = inputSerializedData.readInt64(z);
            this.peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.acquired_count = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(787403204);
        int flag = TLObject.setFlag(this.flags, 2, this.returned);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt64(this.bid_amount);
            outputSerializedData.writeInt32(this.bid_date);
            outputSerializedData.writeInt64(this.min_bid_amount);
            this.peer.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeInt32(this.acquired_count);
    }
}
