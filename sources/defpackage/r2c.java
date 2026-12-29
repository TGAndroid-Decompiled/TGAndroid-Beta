package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class r2c extends o2c {
    @Override
    public final String getName() {
        return "chatInvitePublicJoinRequests";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-317687113);
    }
}
