package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public class r5c extends p5c {
    @Override
    public final String getName() {
        return "inputPeerChannel";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.channel_id = inputSerializedData.readInt64(z);
        this.access_hash = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(666680316);
        outputSerializedData.writeInt64(this.channel_id);
        outputSerializedData.writeInt64(this.access_hash);
    }
}
