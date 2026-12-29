package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class hfd extends TLObject {
    public ArrayList<bxb> chats;
    public ArrayList<k2d> users;
    public ArrayList<ric> views;

    @Override
    public final String getName() {
        return "messages.messageViews";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.views = Vector.deserialize(inputSerializedData, new u9d((byte) 29), z);
        this.chats = Vector.deserialize(inputSerializedData, new nfe((byte) 12), z);
        this.users = Vector.deserialize(inputSerializedData, new nfe((byte) 5), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1228606141);
        Vector.serialize(outputSerializedData, this.views);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
