package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class qac extends pac {
    @Override
    public final String getName() {
        return "langPackString";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.key = inputSerializedData.readString(z);
        this.value = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-892239370);
        outputSerializedData.writeString(this.key);
        outputSerializedData.writeString(this.value);
    }
}
