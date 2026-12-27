package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
public final class i8c extends h8c {
    public byte[] hash;
    public String text;
    public TLRPC.SecureValueType type;

    @Override
    public final String getName() {
        return "secureValueError";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.type = TLRPC.SecureValueType.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.hash = inputSerializedData.readByteArray(z);
        this.text = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2036501105);
        this.type.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.hash);
        outputSerializedData.writeString(this.text);
    }
}
