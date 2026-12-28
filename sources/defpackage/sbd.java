package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class sbd extends qbd {
    public xzb invite;
    public xzb new_invite;
    public ArrayList<qzc> users;

    @Override
    public final String getName() {
        return "messages.exportedChatInviteReplaced";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.invite = xzb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.new_invite = xzb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.users = Vector.deserialize(inputSerializedData, new wbe((byte) 6), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(572915951);
        this.invite.serializeToStream(outputSerializedData);
        this.new_invite.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.users);
    }
}
