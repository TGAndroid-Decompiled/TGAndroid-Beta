package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class mvb extends mub {
    public o2c new_invite;
    public o2c prev_invite;

    @Override
    public final String getName() {
        return "channelAdminLogEventActionExportedInviteEdit";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.prev_invite = o2c.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.new_invite = o2c.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-384910503);
        this.prev_invite.serializeToStream(outputSerializedData);
        this.new_invite.serializeToStream(outputSerializedData);
    }
}
