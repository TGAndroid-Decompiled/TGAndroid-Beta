package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class tsb extends esb {
    public String new_value;
    public String prev_value;

    @Override
    public final String getName() {
        return "channelAdminLogEventActionChangeUsername";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.prev_value = inputSerializedData.readString(z);
        this.new_value = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1783299128);
        outputSerializedData.writeString(this.prev_value);
        outputSerializedData.writeString(this.new_value);
    }
}
