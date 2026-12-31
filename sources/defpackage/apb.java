package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class apb extends tnb {
    @Override
    public final String getName() {
        return "channelAdminLogEventActionParticipantLeave";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-124291086);
    }
}
