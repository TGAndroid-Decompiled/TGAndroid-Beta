package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class a0d extends rvc {
    public long channel_id;
    public int max_id;

    @Override
    public final String getName() {
        return "updateReadChannelOutbox";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.channel_id = inputSerializedData.readInt64(z);
        this.max_id = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1218471511);
        outputSerializedData.writeInt64(this.channel_id);
        outputSerializedData.writeInt32(this.max_id);
    }
}
