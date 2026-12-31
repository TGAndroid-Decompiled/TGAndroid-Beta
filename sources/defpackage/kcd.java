package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class kcd extends dcd {
    @Override
    public final String getName() {
        return "walletTransactionPeerUnsupported";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1921772890);
    }
}
