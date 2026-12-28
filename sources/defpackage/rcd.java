package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class rcd extends pcd {
    public static final int constructor = 494135274;
    public ArrayList<TLRPC.TL_forumTopic> topics = new ArrayList<>();

    @Override
    public String getName() {
        return "messages.messages";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.messages = Vector.deserialize(inputSerializedData, new wbe((byte) 23), z);
        this.topics = Vector.deserialize(inputSerializedData, new y6d((byte) 28), z);
        this.chats = Vector.deserialize(inputSerializedData, new wbe((byte) 13), z);
        this.users = Vector.deserialize(inputSerializedData, new wbe((byte) 6), z);
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(494135274);
        Vector.serialize(outputSerializedData, this.messages);
        Vector.serialize(outputSerializedData, this.topics);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
