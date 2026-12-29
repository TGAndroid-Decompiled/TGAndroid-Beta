package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class t8d extends m8d {
    @Override
    public final String getName() {
        return "auth.sentCodeTypeMissedCall";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.prefix = inputSerializedData.readString(z);
        this.length = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2113903484);
        outputSerializedData.writeString(this.prefix);
        outputSerializedData.writeInt32(this.length);
    }
}
