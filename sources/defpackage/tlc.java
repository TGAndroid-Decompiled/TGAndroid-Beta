package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class tlc extends rlc {
    public TLRPC.TL_chatInviteExported invite;
    public TLRPC.TL_chatInviteExported new_invite;
    public ArrayList<TLRPC.User> users;

    @Override
    public final String getName() {
        return "messages.exportedChatInviteReplaced";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.invite = TLRPC.ExportedChatInvite.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.new_invite = TLRPC.ExportedChatInvite.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.users = Vector.deserialize(inputSerializedData, new akd((byte) 5), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(572915951);
        this.invite.serializeToStream(outputSerializedData);
        this.new_invite.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.users);
    }
}
