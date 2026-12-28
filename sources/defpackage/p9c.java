package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class p9c extends n9c {
    @Override
    public final String getName() {
        return "inputWalletNew";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1671708892);
    }
}
