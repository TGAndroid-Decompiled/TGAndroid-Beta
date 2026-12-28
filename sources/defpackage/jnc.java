package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class jnc extends gnc {
    public byte[] file_hash;
    public String text;
    public rnc type;

    @Override
    public final String getName() {
        return "secureValueErrorFile";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.type = rnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.file_hash = inputSerializedData.readByteArray(z);
        this.text = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2054162547);
        this.type.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.file_hash);
        outputSerializedData.writeString(this.text);
    }
}
