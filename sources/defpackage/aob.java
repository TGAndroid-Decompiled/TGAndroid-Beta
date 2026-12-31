package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class aob extends tnb {
    public int new_value;
    public int prev_value;

    @Override
    public final String getName() {
        return "channelAdminLogEventActionChangeHistoryTTL";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.prev_value = inputSerializedData.readInt32(z);
        this.new_value = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1855199800);
        outputSerializedData.writeInt32(this.prev_value);
        outputSerializedData.writeInt32(this.new_value);
    }
}
