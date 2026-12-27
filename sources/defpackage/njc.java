package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class njc extends mjc {
    public ArrayList<v9c> categories;
    public ArrayList<TLRPC.Chat> chats;
    public ArrayList<TLRPC.User> users;

    @Override
    public final String getName() {
        return "contacts.topPeers";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.categories = Vector.deserialize(inputSerializedData, new fjc((byte) 2), z);
        this.chats = Vector.deserialize(inputSerializedData, new akd((byte) 11), z);
        this.users = Vector.deserialize(inputSerializedData, new akd((byte) 5), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1891070632);
        Vector.serialize(outputSerializedData, this.categories);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
