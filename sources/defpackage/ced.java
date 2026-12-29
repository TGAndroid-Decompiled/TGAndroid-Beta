package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class ced extends TLObject {
    public ArrayList<bxb> chats;
    private int flags;
    public int max_id;
    public ArrayList<TLRPC.Message> messages;
    public int read_inbox_max_id;
    public int read_outbox_max_id;
    public int unread_count;
    public ArrayList<k2d> users;

    @Override
    public final String getName() {
        return "messages.discussionMessage";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.messages = Vector.deserialize(inputSerializedData, new nfe((byte) 22), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.max_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.read_inbox_max_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.read_outbox_max_id = inputSerializedData.readInt32(z);
        }
        this.unread_count = inputSerializedData.readInt32(z);
        this.chats = Vector.deserialize(inputSerializedData, new nfe((byte) 12), z);
        this.users = Vector.deserialize(inputSerializedData, new nfe((byte) 5), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1506535550);
        outputSerializedData.writeInt32(this.flags);
        Vector.serialize(outputSerializedData, this.messages);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.max_id);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.read_inbox_max_id);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.read_outbox_max_id);
        }
        outputSerializedData.writeInt32(this.unread_count);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
