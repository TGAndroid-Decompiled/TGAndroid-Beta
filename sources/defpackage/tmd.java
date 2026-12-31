package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class tmd extends rmd {
    public kxb invite;
    public kxb new_invite;
    public ArrayList<s8d> users;

    @Override
    public final String getName() {
        return "messages.exportedChatInviteReplaced";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.invite = kxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.new_invite = kxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(572915951);
        this.invite.serializeToStream(outputSerializedData);
        this.new_invite.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.users);
    }
}
