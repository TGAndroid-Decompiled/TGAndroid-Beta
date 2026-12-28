package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class boc extends tnc {
    public int progress;

    @Override
    public final String getName() {
        return "sendMessageHistoryImportAction";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.progress = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-606432698);
        outputSerializedData.writeInt32(this.progress);
    }
}
