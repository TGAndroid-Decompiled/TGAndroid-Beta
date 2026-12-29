package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class ued extends TLObject {
    public int count;
    private int flags;
    public boolean order_by_create_date;
    public int pts;
    public ArrayList<Long> top_icons;
    public ArrayList<TLRPC.TL_forumTopic> topics = new ArrayList<>();
    public ArrayList<TLRPC.Message> messages = new ArrayList<>();
    public ArrayList<bxb> chats = new ArrayList<>();
    public ArrayList<k2d> users = new ArrayList<>();

    @Override
    public final String getName() {
        return "messages.forumTopics";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.order_by_create_date = TLObject.hasFlag(readInt32, 1);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.top_icons = Vector.deserializeLong(inputSerializedData, z);
        }
        this.count = inputSerializedData.readInt32(z);
        this.topics = Vector.deserialize(inputSerializedData, new u9d((byte) 27), z);
        this.messages = Vector.deserialize(inputSerializedData, new nfe((byte) 22), z);
        this.chats = Vector.deserialize(inputSerializedData, new nfe((byte) 12), z);
        this.users = Vector.deserialize(inputSerializedData, new nfe((byte) 5), z);
        this.pts = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1446089067);
        boolean z = true;
        int flag = TLObject.setFlag(this.flags, 1, this.order_by_create_date);
        this.flags = flag;
        if (this.top_icons == null) {
            z = false;
        }
        int flag2 = TLObject.setFlag(flag, 2, z);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serializeLong(outputSerializedData, this.top_icons);
        }
        outputSerializedData.writeInt32(this.count);
        Vector.serialize(outputSerializedData, this.topics);
        Vector.serialize(outputSerializedData, this.messages);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
        outputSerializedData.writeInt32(this.pts);
    }
}
