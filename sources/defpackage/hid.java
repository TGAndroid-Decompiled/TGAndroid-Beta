package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
public final class hid extends TLObject {
    public ArrayList<bxb> chats;
    public TL_stars.StarGift gift;
    public usc state;
    public int timeout;
    public ysc user_state;
    public ArrayList<k2d> users;

    @Override
    public final String getName() {
        return "payments.starGiftAuctionState";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.gift = TL_stars.StarGift.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.state = usc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.user_state = ysc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.timeout = inputSerializedData.readInt32(z);
        this.users = Vector.deserialize(inputSerializedData, new nfe((byte) 5), z);
        this.chats = Vector.deserialize(inputSerializedData, new nfe((byte) 12), z);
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
