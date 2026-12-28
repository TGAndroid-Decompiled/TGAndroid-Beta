package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class b6d extends s5d {
    @Override
    public final String getName() {
        return "auth.sentCodeTypeSms";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.length = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1073693790);
        outputSerializedData.writeInt32(this.length);
    }
}
