package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class rac extends pac {
    @Override
    public final String getName() {
        return "langPackStringDeleted";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.key = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(695856818);
        outputSerializedData.writeString(this.key);
    }
}
