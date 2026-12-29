package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class mvd extends TLMethod {
    public y4c community;
    public g8c participant;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-1921494742 != i) {
            tLObject = null;
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.creator_chat_ids = new ArrayList<>();
            tLObject2.joined_chat_ids = new ArrayList<>();
            tLObject2.chats = new ArrayList<>();
            tLObject2.users = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (t9d) TLObject.TLdeserialize("communities.participantJoinedChats", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "communities.getParticipantJoinedChats";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-125916245);
        this.community.serializeToStream(outputSerializedData);
        this.participant.serializeToStream(outputSerializedData);
    }
}
