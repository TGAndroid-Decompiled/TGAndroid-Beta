package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class gid extends TLObject {
    public ArrayList<bxb> chats;
    public ArrayList<rsc> gifts;
    public ArrayList<k2d> users;

    @Override
    public final String getName() {
        return "payments.starGiftAuctionAcquiredGifts";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.gifts = Vector.deserialize(inputSerializedData, new bgd((byte) 15), z);
        this.users = Vector.deserialize(inputSerializedData, new nfe((byte) 5), z);
        this.chats = Vector.deserialize(inputSerializedData, new nfe((byte) 12), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2103169520);
        Vector.serialize(outputSerializedData, this.gifts);
        Vector.serialize(outputSerializedData, this.users);
        Vector.serialize(outputSerializedData, this.chats);
    }
}
