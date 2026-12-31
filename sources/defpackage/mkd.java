package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class mkd extends TLObject {
    public ArrayList<iqb> chats;
    public ArrayList<arc> urls;
    public ArrayList<s8d> users;

    @Override
    public final String getName() {
        return "help.recentMeUrls";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.urls = Vector.deserialize(inputSerializedData, new mid((byte) 8), z);
        this.chats = Vector.deserialize(inputSerializedData, new zgc((byte) 27), z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(235081943);
        Vector.serialize(outputSerializedData, this.urls);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
