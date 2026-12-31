package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class mwc extends jwc {
    @Override
    public final String getName() {
        return "starGiftAttributeIdPattern";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.document_id = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1242965043);
        outputSerializedData.writeInt64(this.document_id);
    }
}
