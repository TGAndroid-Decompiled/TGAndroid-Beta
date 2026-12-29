package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class s5c extends q5c {
    public String username;

    @Override
    public final String getName() {
        return "inputCollectibleUsername";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.username = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-476815191);
        outputSerializedData.writeString(this.username);
    }
}
