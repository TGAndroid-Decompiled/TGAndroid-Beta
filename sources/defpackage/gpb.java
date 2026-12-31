package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class gpb extends tnb {
    public xyb participant;

    @Override
    public final String getName() {
        return "channelAdminLogEventActionParticipantVolume";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.participant = xyb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1048537159);
        this.participant.serializeToStream(outputSerializedData);
    }
}
