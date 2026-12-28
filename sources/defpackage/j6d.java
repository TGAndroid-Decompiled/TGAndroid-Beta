package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class j6d extends TLObject {
    public ArrayList<tub> chats;
    public ArrayList<dsb> events;
    public ArrayList<qzc> users;

    @Override
    public final String getName() {
        return "channels.adminLogResults";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.events = Vector.deserialize(inputSerializedData, new vsc((byte) 26), z);
        this.chats = Vector.deserialize(inputSerializedData, new wbe((byte) 13), z);
        this.users = Vector.deserialize(inputSerializedData, new wbe((byte) 6), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-309659827);
        Vector.serialize(outputSerializedData, this.events);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
