package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public class pic extends cic {
    @Override
    public final String getName() {
        return "peerChannel";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.channel_id = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1566230754);
        outputSerializedData.writeInt64(this.channel_id);
    }
}
