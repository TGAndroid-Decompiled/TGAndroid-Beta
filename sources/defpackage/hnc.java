package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class hnc extends gnc {
    public byte[] hash;
    public String text;
    public rnc type;

    @Override
    public final String getName() {
        return "secureValueError";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.type = rnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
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
