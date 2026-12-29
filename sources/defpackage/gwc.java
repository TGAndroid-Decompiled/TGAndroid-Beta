package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class gwc extends rvc {
    public long channel_id;
    public int id;
    public int views;

    @Override
    public final String getName() {
        return "updateChannelMessageViews";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.channel_id = inputSerializedData.readInt64(z);
        this.id = inputSerializedData.readInt32(z);
        this.views = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-232346616);
        outputSerializedData.writeInt64(this.channel_id);
        outputSerializedData.writeInt32(this.id);
        outputSerializedData.writeInt32(this.views);
    }
}
