package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class lod extends kod {
    public ArrayList<iqb> chats;
    public ArrayList<atc> dialogs;
    public ArrayList<fac> messages;
    public ArrayList<s8d> users;

    @Override
    public final String getName() {
        return "messages.savedDialogs";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.dialogs = Vector.deserialize(inputSerializedData, new mid((byte) 24), z);
        this.messages = Vector.deserialize(inputSerializedData, new nkb((byte) 11), z);
        this.chats = Vector.deserialize(inputSerializedData, new zgc((byte) 27), z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-130358751);
        Vector.serialize(outputSerializedData, this.dialogs);
        Vector.serialize(outputSerializedData, this.messages);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
