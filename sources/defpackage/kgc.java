package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class kgc extends aec {
    public ukc boost_peer;
    public int giveaway_msg_id;
    public long stars;
    public String transaction_id;
    public boolean unclaimed;

    @Override
    public final String getName() {
        return "messageActionPrizeStars";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.unclaimed = TLObject.hasFlag(readInt32, 1);
        this.stars = inputSerializedData.readInt64(z);
        this.transaction_id = inputSerializedData.readString(z);
        this.boost_peer = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.giveaway_msg_id = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1341372510);
        int flag = TLObject.setFlag(this.flags, 1, this.unclaimed);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.stars);
        outputSerializedData.writeString(this.transaction_id);
        this.boost_peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.giveaway_msg_id);
    }
}
