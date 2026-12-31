package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class vnb extends tnb {
    public zsb new_value;
    public zsb prev_value;

    @Override
    public final String getName() {
        return "channelAdminLogEventActionChangeAvailableReactions";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.prev_value = zsb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.new_value = zsb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1102180616);
        this.prev_value.serializeToStream(outputSerializedData);
        this.new_value.serializeToStream(outputSerializedData);
    }
}
