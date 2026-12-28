package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class jcd extends TLObject {
    public ArrayList<tub> chats;
    public ArrayList<Integer> dates;
    public ArrayList<qzc> users;

    @Override
    public final String getName() {
        return "messages.inactiveChats";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.dates = Vector.deserializeInt(inputSerializedData, z);
        this.chats = Vector.deserialize(inputSerializedData, new wbe((byte) 13), z);
        this.users = Vector.deserialize(inputSerializedData, new wbe((byte) 6), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1456996667);
        Vector.serializeInt(outputSerializedData, this.dates);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
