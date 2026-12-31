package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class uob extends tnb {
    public kxb invite;

    @Override
    public final String getName() {
        return "channelAdminLogEventActionExportedInviteRevoke";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.invite = kxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1091179342);
        this.invite.serializeToStream(outputSerializedData);
    }
}
