package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class rac extends x9c {
    public long channel_id;
    public boolean enabled;

    @Override
    public final String getName() {
        return "updateChannelViewForumAsMessages";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.channel_id = inputSerializedData.readInt64(z);
        this.enabled = inputSerializedData.readBool(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(129403168);
        outputSerializedData.writeInt64(this.channel_id);
        outputSerializedData.writeBool(this.enabled);
    }
}
