package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class g8c extends TLObject {
    public w7c secure_algo;
    public byte[] secure_secret;
    public long secure_secret_id;

    @Override
    public final String getName() {
        return "secureSecretSettings";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.secure_algo = w7c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.secure_secret = inputSerializedData.readByteArray(z);
        this.secure_secret_id = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(354925740);
        this.secure_algo.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.secure_secret);
        outputSerializedData.writeInt64(this.secure_secret_id);
    }
}
