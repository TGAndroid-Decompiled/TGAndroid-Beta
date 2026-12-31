package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class enc extends dnc {
    @Override
    public final String getName() {
        return "inputPeerColorCollectible";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.collectible_id = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1192589655);
        outputSerializedData.writeInt64(this.collectible_id);
    }
}
