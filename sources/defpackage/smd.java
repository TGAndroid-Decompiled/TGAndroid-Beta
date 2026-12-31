package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class smd extends rmd {
    public kxb invite;
    public ArrayList<s8d> users;

    @Override
    public final String getName() {
        return "messages.exportedChatInvite";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.invite = kxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(410107472);
        this.invite.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.users);
    }
}
