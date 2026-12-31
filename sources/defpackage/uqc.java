package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class uqc extends qqc {
    public long document_id;

    @Override
    public final String getName() {
        return "reactionCustomEmoji";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.document_id = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1992950669);
        outputSerializedData.writeInt64(this.document_id);
    }
}
