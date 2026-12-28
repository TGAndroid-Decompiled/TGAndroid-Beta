package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class jrc extends grc {
    public String error;

    @Override
    public final String getName() {
        return "statsGraphError";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.error = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1092839390);
        outputSerializedData.writeString(this.error);
    }
}
