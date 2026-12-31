package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class cob extends tnb {
    public xpb new_value;
    public xpb prev_value;

    @Override
    public final String getName() {
        return "channelAdminLogEventActionChangeLocation";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.prev_value = xpb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.new_value = xpb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(241923758);
        this.prev_value.serializeToStream(outputSerializedData);
        this.new_value.serializeToStream(outputSerializedData);
    }
}
