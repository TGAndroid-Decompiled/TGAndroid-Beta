package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class nxb extends kxb {
    @Override
    public final String getName() {
        return "chatInvitePublicJoinRequests";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-317687113);
    }
}
