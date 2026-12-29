package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class eid extends did {
    public ArrayList<wrc> auctions;
    public ArrayList<bxb> chats;
    public ArrayList<k2d> users;

    @Override
    public final String getName() {
        return "payments.starGiftActiveAuctions";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.auctions = Vector.deserialize(inputSerializedData, new bgd((byte) 14), z);
        this.users = Vector.deserialize(inputSerializedData, new nfe((byte) 5), z);
        this.chats = Vector.deserialize(inputSerializedData, new nfe((byte) 12), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1359565892);
        Vector.serialize(outputSerializedData, this.auctions);
        Vector.serialize(outputSerializedData, this.users);
        Vector.serialize(outputSerializedData, this.chats);
    }
}
