package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class iqc extends TLObject {
    public byte[] hash;
    public jqc type;

    @Override
    public final String getName() {
        return "secureValueHash";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.type = jqc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.hash = inputSerializedData.readByteArray(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-316748368);
        this.type.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.hash);
    }
}
