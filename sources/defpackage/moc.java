package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
public final class moc extends TLObject {
    public ArrayList<TLRPC.Chat> chats;
    public ArrayList<TL_stars.TL_StarGiftAuctionAcquiredGift> gifts;
    public ArrayList<TLRPC.User> users;

    @Override
    public final String getName() {
        return "payments.starGiftAuctionAcquiredGifts";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.gifts = Vector.deserialize(inputSerializedData, new fjc((byte) 23), z);
        this.users = Vector.deserialize(inputSerializedData, new akd((byte) 5), z);
        this.chats = Vector.deserialize(inputSerializedData, new akd((byte) 11), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2103169520);
        Vector.serialize(outputSerializedData, this.gifts);
        Vector.serialize(outputSerializedData, this.users);
        Vector.serialize(outputSerializedData, this.chats);
    }
}
