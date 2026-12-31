package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class dob extends tnb {
    public dnc new_value;
    public dnc prev_value;

    @Override
    public final String getName() {
        return "channelAdminLogEventActionChangePeerColor";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.prev_value = dnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.new_value = dnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1469507456);
        this.prev_value.serializeToStream(outputSerializedData);
        this.new_value.serializeToStream(outputSerializedData);
    }
}
