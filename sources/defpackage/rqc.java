package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class rqc extends TLObject {
    public byte[] data;

    @Override
    public final String getName() {
        return "wallet.encryptedSecretPhrasePart";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.data = inputSerializedData.readByteArray(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(417867063);
        outputSerializedData.writeByteArray(this.data);
    }
}
