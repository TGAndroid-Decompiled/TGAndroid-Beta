package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class a3d extends TLObject {
    public ArrayList<tub> chats;
    public ArrayList<wrb> links;
    public ArrayList<qzc> users;

    @Override
    public final String getName() {
        return "account.businessChatLinks";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.links = Vector.deserialize(inputSerializedData, new vsc((byte) 12), z);
        this.chats = Vector.deserialize(inputSerializedData, new wbe((byte) 13), z);
        this.users = Vector.deserialize(inputSerializedData, new wbe((byte) 6), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-331111727);
        Vector.serialize(outputSerializedData, this.links);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
