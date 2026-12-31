package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class tyc extends lyc {
    @Override
    public final String getName() {
        return "starsTransactionPeerUnsupported";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1779253276);
    }
}
