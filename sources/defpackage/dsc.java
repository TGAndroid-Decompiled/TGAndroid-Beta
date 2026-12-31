package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class dsc extends urc {
    @Override
    public final String getName() {
        return "textConcat";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.texts = Vector.deserialize(inputSerializedData, new gp9((byte) 0), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2120376535);
        Vector.serialize(outputSerializedData, this.texts);
    }
}
