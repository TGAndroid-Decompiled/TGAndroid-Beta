package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class u4d extends TLMethod {
    public TLRPC.InputPeer participant;
    public TLRPC.InputPeer peer;
    public String rank;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.editChatParticipantRank";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1609616720);
        this.peer.serializeToStream(outputSerializedData);
        this.participant.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.rank);
    }
}
