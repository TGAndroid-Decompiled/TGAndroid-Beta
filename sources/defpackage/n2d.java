package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class n2d extends a2d {
    public int available_min_id;
    public long channel_id;

    @Override
    public final String getName() {
        return "updateChannelAvailableMessages";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.channel_id = inputSerializedData.readInt64(z);
        this.available_min_id = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1304443240);
        outputSerializedData.writeInt64(this.channel_id);
        outputSerializedData.writeInt32(this.available_min_id);
    }
}
