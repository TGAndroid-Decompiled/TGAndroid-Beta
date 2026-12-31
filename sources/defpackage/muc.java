package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class muc extends huc {
    public byte[] file_hash;
    public String text;
    public suc type;

    @Override
    public final String getName() {
        return "secureValueErrorFrontSide";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.type = suc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.file_hash = inputSerializedData.readByteArray(z);
        this.text = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(12467706);
        this.type.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.file_hash);
        outputSerializedData.writeString(this.text);
    }
}
