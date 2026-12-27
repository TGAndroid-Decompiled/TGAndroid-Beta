package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class koc extends joc {
    public ArrayList<y8c> auctions;
    public ArrayList<TLRPC.Chat> chats;
    public ArrayList<TLRPC.User> users;

    @Override
    public final String getName() {
        return "payments.starGiftActiveAuctions";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.auctions = Vector.deserialize(inputSerializedData, new fjc((byte) 22), z);
        this.users = Vector.deserialize(inputSerializedData, new akd((byte) 5), z);
        this.chats = Vector.deserialize(inputSerializedData, new akd((byte) 11), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1359565892);
        Vector.serialize(outputSerializedData, this.auctions);
        Vector.serialize(outputSerializedData, this.users);
        Vector.serialize(outputSerializedData, this.chats);
    }
}
