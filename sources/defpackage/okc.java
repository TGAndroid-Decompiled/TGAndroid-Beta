package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class okc extends wjc {
    public long document_id;

    @Override
    public final String getName() {
        return "pageBlockDocument";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.document_id = inputSerializedData.readInt64(z);
        this.caption = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(955923363);
        outputSerializedData.writeInt64(this.document_id);
        this.caption.serializeToStream(outputSerializedData);
    }
}
