package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class vtc extends ntc {
    @Override
    public final String getName() {
        return "starsTransactionPeerUnsupported";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1779253276);
    }
}
