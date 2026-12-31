package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class ptc extends TLObject {
    public byte[] data;
    public byte[] hash;
    public byte[] secret;

    @Override
    public final String getName() {
        return "secureCredentialsEncrypted";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.data = inputSerializedData.readByteArray(z);
        this.hash = inputSerializedData.readByteArray(z);
        this.secret = inputSerializedData.readByteArray(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(871426631);
        outputSerializedData.writeByteArray(this.data);
        outputSerializedData.writeByteArray(this.hash);
        outputSerializedData.writeByteArray(this.secret);
    }
}
