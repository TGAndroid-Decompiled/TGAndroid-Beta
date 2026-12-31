package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class esc extends urc {
    public String alt;
    public long document_id;

    @Override
    public final String getName() {
        return "textCustomEmoji";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.document_id = inputSerializedData.readInt64(z);
        this.alt = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1570679104);
        outputSerializedData.writeInt64(this.document_id);
        outputSerializedData.writeString(this.alt);
    }
}
