package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class q9d extends TLObject {
    public ArrayList<bxb> chats;
    public ArrayList<ukc> missing_peers;
    public ArrayList<k2d> users;

    @Override
    public final String getName() {
        return "chatlists.chatlistUpdates";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.missing_peers = Vector.deserialize(inputSerializedData, new r67((byte) 26), z);
        this.chats = Vector.deserialize(inputSerializedData, new nfe((byte) 12), z);
        this.users = Vector.deserialize(inputSerializedData, new nfe((byte) 5), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1816295539);
        Vector.serialize(outputSerializedData, this.missing_peers);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
