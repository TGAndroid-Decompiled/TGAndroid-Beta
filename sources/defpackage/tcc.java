package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class tcc extends pcc {
    public double value;

    @Override
    public final String getName() {
        return "jsonNumber";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.value = inputSerializedData.readDouble(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(736157604);
        outputSerializedData.writeDouble(this.value);
    }
}
