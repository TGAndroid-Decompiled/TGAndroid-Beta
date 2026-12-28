package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class t0d extends n0d {
    @Override
    public final String getName() {
        return "userStatusOffline";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.expires = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(9203775);
        outputSerializedData.writeInt32(this.expires);
    }
}
