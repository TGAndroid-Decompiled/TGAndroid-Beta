package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class hsd extends TLObject {
    public ArrayList<iqb> chats;
    public ArrayList<bnc> peers;
    public ArrayList<s8d> users;

    @Override
    public final String getName() {
        return "phone.joinAsPeers";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peers = Vector.deserialize(inputSerializedData, new u27((byte) 26), z);
        this.chats = Vector.deserialize(inputSerializedData, new zgc((byte) 27), z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1343921601);
        Vector.serialize(outputSerializedData, this.peers);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
