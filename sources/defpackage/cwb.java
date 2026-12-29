package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class cwb extends mub {
    public y6c call;

    @Override
    public final String getName() {
        return "channelAdminLogEventActionStartGroupCall";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.call = y6c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(589338437);
        this.call.serializeToStream(outputSerializedData);
    }
}
