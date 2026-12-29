package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class idd extends TLObject {
    public ArrayList<cxb> admins;
    public ArrayList<k2d> users;

    @Override
    public final String getName() {
        return "messages.chatAdminsWithInvites";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.admins = Vector.deserialize(inputSerializedData, new u9d((byte) 20), z);
        this.users = Vector.deserialize(inputSerializedData, new nfe((byte) 5), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1231326505);
        Vector.serialize(outputSerializedData, this.admins);
        Vector.serialize(outputSerializedData, this.users);
    }
}
