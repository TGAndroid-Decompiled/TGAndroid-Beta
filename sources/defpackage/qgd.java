package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class qgd extends ogd {
    @Override
    public final String getName() {
        return "auth.sentCodeTypeCall";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.length = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1398007207);
        outputSerializedData.writeInt32(this.length);
    }
}
