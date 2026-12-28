package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class bbd extends abd {
    @Override
    public final String getName() {
        return "messages.dhConfig";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.g = inputSerializedData.readInt32(z);
        this.p = inputSerializedData.readByteArray(z);
        this.version = inputSerializedData.readInt32(z);
        this.random = inputSerializedData.readByteArray(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(740433629);
        outputSerializedData.writeInt32(this.g);
        outputSerializedData.writeByteArray(this.p);
        outputSerializedData.writeInt32(this.version);
        outputSerializedData.writeByteArray(this.random);
    }
}
