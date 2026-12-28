package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class oad extends TLObject {
    public ArrayList<uub> admins;
    public ArrayList<qzc> users;

    @Override
    public final String getName() {
        return "messages.chatAdminsWithInvites";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.admins = Vector.deserialize(inputSerializedData, new y6d((byte) 21), z);
        this.users = Vector.deserialize(inputSerializedData, new wbe((byte) 6), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1231326505);
        Vector.serialize(outputSerializedData, this.admins);
        Vector.serialize(outputSerializedData, this.users);
    }
}
