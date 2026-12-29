package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class i9d extends TLObject {
    public ArrayList<bxb> chats;
    public ArrayList<kqc> peers;
    public ArrayList<k2d> users;

    @Override
    public final String getName() {
        return "channels.sendAsPeers";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peers = Vector.deserialize(inputSerializedData, new wxc((byte) 27), z);
        this.chats = Vector.deserialize(inputSerializedData, new nfe((byte) 12), z);
        this.users = Vector.deserialize(inputSerializedData, new nfe((byte) 5), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-191450938);
        Vector.serialize(outputSerializedData, this.peers);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
