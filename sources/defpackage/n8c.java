package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
public final class n8c extends h8c {
    public byte[] file_hash;
    public String text;
    public TLRPC.SecureValueType type;

    @Override
    public final String getName() {
        return "secureValueErrorReverseSide";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.type = TLRPC.SecureValueType.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.file_hash = inputSerializedData.readByteArray(z);
        this.text = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2037765467);
        this.type.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.file_hash);
        outputSerializedData.writeString(this.text);
    }
}
