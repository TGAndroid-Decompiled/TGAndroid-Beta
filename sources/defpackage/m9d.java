package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class m9d extends TLObject {
    public ArrayList<tub> chats;
    public ArrayList<flc> urls;
    public ArrayList<qzc> users;

    @Override
    public final String getName() {
        return "help.recentMeUrls";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.urls = Vector.deserialize(inputSerializedData, new y6d((byte) 15), z);
        this.chats = Vector.deserialize(inputSerializedData, new wbe((byte) 13), z);
        this.users = Vector.deserialize(inputSerializedData, new wbe((byte) 6), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(235081943);
        Vector.serialize(outputSerializedData, this.urls);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
