package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class k8c extends j8c {
    public h3c id;

    @Override
    public final String getName() {
        return "inputStickeredMediaDocument";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = h3c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(70813275);
        this.id.serializeToStream(outputSerializedData);
    }
}
