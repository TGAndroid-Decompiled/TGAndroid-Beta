package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class n8d extends m8d {
    @Override
    public final String getName() {
        return "auth.sentCodeTypeApp";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.length = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1035688326);
        outputSerializedData.writeInt32(this.length);
    }
}
