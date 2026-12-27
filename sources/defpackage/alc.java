package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class alc extends TLObject {
    public ArrayList<TLRPC.TL_chatAdminWithInvites> admins;
    public ArrayList<TLRPC.User> users;

    @Override
    public final String getName() {
        return "messages.chatAdminsWithInvites";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.admins = Vector.deserialize(inputSerializedData, new fjc((byte) 9), z);
        this.users = Vector.deserialize(inputSerializedData, new akd((byte) 5), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1231326505);
        Vector.serialize(outputSerializedData, this.admins);
        Vector.serialize(outputSerializedData, this.users);
    }
}
