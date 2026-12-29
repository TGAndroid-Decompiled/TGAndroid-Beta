package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class t9d extends TLObject {
    public ArrayList<bxb> chats;
    public ArrayList<Long> creator_chat_ids;
    public ArrayList<Long> joined_chat_ids;
    public ArrayList<k2d> users;

    @Override
    public final String getName() {
        return "communities.participantJoinedChats";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.creator_chat_ids = Vector.deserializeLong(inputSerializedData, z);
        this.joined_chat_ids = Vector.deserializeLong(inputSerializedData, z);
        this.chats = Vector.deserialize(inputSerializedData, new nfe((byte) 12), z);
        this.users = Vector.deserialize(inputSerializedData, new nfe((byte) 5), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1921494742);
        Vector.serializeLong(outputSerializedData, this.creator_chat_ids);
        Vector.serializeLong(outputSerializedData, this.joined_chat_ids);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
