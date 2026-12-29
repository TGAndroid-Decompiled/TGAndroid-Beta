package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class svb extends mub {
    public long approved_by;
    public o2c invite;

    @Override
    public final String getName() {
        return "channelAdminLogEventActionParticipantJoinByRequest";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.invite = o2c.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.approved_by = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1347021750);
        this.invite.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.approved_by);
    }
}
