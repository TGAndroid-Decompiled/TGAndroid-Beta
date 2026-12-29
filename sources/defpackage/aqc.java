package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class aqc extends ypc {
    public byte[] data_hash;
    public String field;
    public String text;
    public jqc type;

    @Override
    public final String getName() {
        return "secureValueErrorData";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.type = jqc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.data_hash = inputSerializedData.readByteArray(z);
        this.field = inputSerializedData.readString(z);
        this.text = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-391902247);
        this.type.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.data_hash);
        outputSerializedData.writeString(this.field);
        outputSerializedData.writeString(this.text);
    }
}
