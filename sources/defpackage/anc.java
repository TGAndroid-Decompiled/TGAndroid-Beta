package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class anc extends zmc {
    public ArrayList<TLRPC.Chat> chats;
    public ArrayList<TLRPC.savedDialog> dialogs;
    public ArrayList<TLRPC.Message> messages;
    public ArrayList<TLRPC.User> users;

    @Override
    public final String getName() {
        return "messages.savedDialogs";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.dialogs = Vector.deserialize(inputSerializedData, new fjc((byte) 15), z);
        this.messages = Vector.deserialize(inputSerializedData, new ald((byte) 14), z);
        this.chats = Vector.deserialize(inputSerializedData, new akd((byte) 11), z);
        this.users = Vector.deserialize(inputSerializedData, new akd((byte) 5), z);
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
