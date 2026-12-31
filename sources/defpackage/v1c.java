package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class v1c extends k1c {
    public c1c doc;

    @Override
    public final String getName() {
        return "inputFileStoryDocument";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.doc = c1c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1658620744);
        this.doc.serializeToStream(outputSerializedData);
    }
}
