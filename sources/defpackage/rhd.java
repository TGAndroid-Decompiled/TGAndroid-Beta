package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class rhd extends phd {
    public ArrayList<bnc> already_peers;
    public ArrayList<iqb> chats;
    public int filter_id;
    public ArrayList<bnc> missing_peers;
    public ArrayList<s8d> users;

    @Override
    public final String getName() {
        return "chatlists.chatlistInviteAlready";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.filter_id = inputSerializedData.readInt32(z);
        this.missing_peers = Vector.deserialize(inputSerializedData, new u27((byte) 26), z);
        this.already_peers = Vector.deserialize(inputSerializedData, new u27((byte) 26), z);
        this.chats = Vector.deserialize(inputSerializedData, new zgc((byte) 27), z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-91752871);
        outputSerializedData.writeInt32(this.filter_id);
        Vector.serialize(outputSerializedData, this.missing_peers);
        Vector.serialize(outputSerializedData, this.already_peers);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
