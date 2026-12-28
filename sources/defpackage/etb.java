package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class etb extends esb {
    public xzb new_invite;
    public xzb prev_invite;

    @Override
    public final String getName() {
        return "channelAdminLogEventActionExportedInviteEdit";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.prev_invite = xzb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.new_invite = xzb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-384910503);
        this.prev_invite.serializeToStream(outputSerializedData);
        this.new_invite.serializeToStream(outputSerializedData);
    }
}
