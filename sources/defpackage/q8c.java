package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public class q8c extends g8c {
    @Override
    public final String getName() {
        return "inputPeerUser";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.user_id = inputSerializedData.readInt64(z);
        this.access_hash = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-571955892);
        outputSerializedData.writeInt64(this.user_id);
        outputSerializedData.writeInt64(this.access_hash);
    }
}
