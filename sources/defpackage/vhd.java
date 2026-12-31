package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class vhd extends TLObject {
    public ArrayList<iqb> chats;
    public ArrayList<oxb> invites;
    public ArrayList<s8d> users;

    @Override
    public final String getName() {
        return "chatlists.exportedInvites";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.invites = Vector.deserialize(inputSerializedData, new ddd((byte) 22), z);
        this.chats = Vector.deserialize(inputSerializedData, new zgc((byte) 27), z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(279670215);
        Vector.serialize(outputSerializedData, this.invites);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
