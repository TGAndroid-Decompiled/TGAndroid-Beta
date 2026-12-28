package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class hsb extends esb {
    public long new_value;
    public long prev_value;

    @Override
    public final String getName() {
        return "channelAdminLogEventActionChangeBackgroundEmoji";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.prev_value = inputSerializedData.readInt64(z);
        this.new_value = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1147126836);
        outputSerializedData.writeInt64(this.prev_value);
        outputSerializedData.writeInt64(this.new_value);
    }
}
