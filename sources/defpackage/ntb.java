package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
public final class ntb extends esb {
    public TLRPC.ChannelParticipant new_participant;
    public TLRPC.ChannelParticipant prev_participant;

    @Override
    public final String getName() {
        return "channelAdminLogEventActionParticipantSubExtend";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.prev_participant = TLRPC.ChannelParticipant.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.new_participant = TLRPC.ChannelParticipant.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1684286899);
        this.prev_participant.serializeToStream(outputSerializedData);
        this.new_participant.serializeToStream(outputSerializedData);
    }
}
