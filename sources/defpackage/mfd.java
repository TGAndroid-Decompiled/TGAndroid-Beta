package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class mfd extends TLObject {
    public ArrayList<tub> chats;
    public ArrayList<zpc> gifts;
    public ArrayList<qzc> users;

    @Override
    public final String getName() {
        return "payments.starGiftAuctionAcquiredGifts";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.gifts = Vector.deserialize(inputSerializedData, new ncd((byte) 16), z);
        this.users = Vector.deserialize(inputSerializedData, new wbe((byte) 6), z);
        this.chats = Vector.deserialize(inputSerializedData, new wbe((byte) 13), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2103169520);
        Vector.serialize(outputSerializedData, this.gifts);
        Vector.serialize(outputSerializedData, this.users);
        Vector.serialize(outputSerializedData, this.chats);
    }
}
