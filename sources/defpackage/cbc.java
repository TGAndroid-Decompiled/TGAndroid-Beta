package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class cbc extends abc {
    public v8c id;

    @Override
    public final String getName() {
        return "inputStickeredMediaPhoto";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = v8c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1251549527);
        this.id.serializeToStream(outputSerializedData);
    }
}
