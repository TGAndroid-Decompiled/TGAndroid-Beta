package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class egd extends agd {
    public ArrayList<bxb> chats;
    public int count;
    public ArrayList<roc> dialogs;
    public ArrayList<TLRPC.Message> messages;
    public ArrayList<k2d> users;

    @Override
    public final String getName() {
        return "messages.savedDialogsSlice";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.count = inputSerializedData.readInt32(z);
        this.dialogs = Vector.deserialize(inputSerializedData, new bgd((byte) 0), z);
        this.messages = Vector.deserialize(inputSerializedData, new nfe((byte) 22), z);
        this.chats = Vector.deserialize(inputSerializedData, new nfe((byte) 12), z);
        this.users = Vector.deserialize(inputSerializedData, new nfe((byte) 5), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1153080793);
        outputSerializedData.writeInt32(this.count);
        Vector.serialize(outputSerializedData, this.dialogs);
        Vector.serialize(outputSerializedData, this.messages);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
