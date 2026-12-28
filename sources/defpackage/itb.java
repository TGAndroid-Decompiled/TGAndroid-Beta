package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class itb extends esb {
    @Override
    public final String getName() {
        return "channelAdminLogEventActionParticipantJoin";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(405815507);
    }
}
