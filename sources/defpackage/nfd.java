package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
public final class nfd extends TLObject {
    public ArrayList<tub> chats;
    public TL_stars.StarGift gift;
    public cqc state;
    public int timeout;
    public gqc user_state;
    public ArrayList<qzc> users;

    @Override
    public final String getName() {
        return "payments.starGiftAuctionState";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.gift = TL_stars.StarGift.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.state = cqc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.user_state = gqc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.timeout = inputSerializedData.readInt32(z);
        this.users = Vector.deserialize(inputSerializedData, new wbe((byte) 6), z);
        this.chats = Vector.deserialize(inputSerializedData, new wbe((byte) 13), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1798960364);
        this.gift.serializeToStream(outputSerializedData);
        this.state.serializeToStream(outputSerializedData);
        this.user_state.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.timeout);
        Vector.serialize(outputSerializedData, this.users);
        Vector.serialize(outputSerializedData, this.chats);
    }
}
