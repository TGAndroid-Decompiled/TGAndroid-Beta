package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class hpc extends TLObject {
    public byte[] data;
    public byte[] data_hash;
    public byte[] secret;

    @Override
    public final String getName() {
        return "secureData";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.data = inputSerializedData.readByteArray(z);
        this.data_hash = inputSerializedData.readByteArray(z);
        this.secret = inputSerializedData.readByteArray(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1964327229);
        outputSerializedData.writeByteArray(this.data);
        outputSerializedData.writeByteArray(this.data_hash);
        outputSerializedData.writeByteArray(this.secret);
    }
}
