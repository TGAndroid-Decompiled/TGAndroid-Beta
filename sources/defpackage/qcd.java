package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class qcd extends pcd {
    public boolean inexact;
    public ArrayList<TLRPC.TL_forumTopic> topics;

    @Override
    public final String getName() {
        return "messages.channelMessages";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.inexact = TLObject.hasFlag(readInt32, 2);
        this.pts = inputSerializedData.readInt32(z);
        this.count = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.offset_id_offset = inputSerializedData.readInt32(z);
        }
        this.messages = Vector.deserialize(inputSerializedData, new wbe((byte) 23), z);
        this.topics = Vector.deserialize(inputSerializedData, new y6d((byte) 28), z);
        this.chats = Vector.deserialize(inputSerializedData, new wbe((byte) 13), z);
        this.users = Vector.deserialize(inputSerializedData, new wbe((byte) 6), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-948520370);
        int flag = TLObject.setFlag(this.flags, 2, this.inexact);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt32(this.pts);
        outputSerializedData.writeInt32(this.count);
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.offset_id_offset);
        }
        Vector.serialize(outputSerializedData, this.messages);
        Vector.serialize(outputSerializedData, this.topics);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
