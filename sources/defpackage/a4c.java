package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class a4c extends p3c {
    public h3c doc;

    @Override
    public final String getName() {
        return "inputFileStoryDocument";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.doc = h3c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1658620744);
        this.doc.serializeToStream(outputSerializedData);
    }
}
