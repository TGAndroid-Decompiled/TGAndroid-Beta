package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class bpb extends tnb {
    public xyb participant;

    @Override
    public final String getName() {
        return "channelAdminLogEventActionParticipantMute";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.participant = xyb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-115071790);
        this.participant.serializeToStream(outputSerializedData);
    }
}
