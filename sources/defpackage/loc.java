package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class loc extends znc {
    @Override
    public final String getName() {
        return "phoneCallEmpty";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1399245077);
        outputSerializedData.writeInt64(this.id);
    }
}
