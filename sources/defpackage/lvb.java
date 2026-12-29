package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class lvb extends mub {
    public o2c invite;

    @Override
    public final String getName() {
        return "channelAdminLogEventActionExportedInviteDelete";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.invite = o2c.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1515256996);
        this.invite.serializeToStream(outputSerializedData);
    }
}
