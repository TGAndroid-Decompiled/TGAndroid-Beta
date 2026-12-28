package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class vgc extends ugc {
    @Override
    public final String getName() {
        return "notifyBroadcasts";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-703403793);
    }
}
