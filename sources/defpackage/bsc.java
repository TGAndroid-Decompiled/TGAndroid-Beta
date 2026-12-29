package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class bsc extends zrc {
    @Override
    public final String getName() {
        return "starGiftAttributeIdModel";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.document_id = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1219145276);
        outputSerializedData.writeInt64(this.document_id);
    }
}
