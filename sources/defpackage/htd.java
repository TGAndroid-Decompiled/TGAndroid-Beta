package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class htd extends TLObject {
    public ArrayList<iqb> chats;
    public qnc stories;
    public ArrayList<s8d> users;

    @Override
    public final String getName() {
        return "stories.peerStories";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.stories = qnc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.chats = Vector.deserialize(inputSerializedData, new zgc((byte) 27), z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-890861720);
        this.stories.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
