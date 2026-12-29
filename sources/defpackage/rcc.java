package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class rcc extends pcc {
    public boolean value;

    @Override
    public final String getName() {
        return "jsonBool";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.value = inputSerializedData.readBool(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-952869270);
        outputSerializedData.writeBool(this.value);
    }
}
