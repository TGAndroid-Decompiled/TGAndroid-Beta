package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class svc extends rvc {
    public y7d settings;

    @Override
    public final String getName() {
        return "updateAgentSettings";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.settings = y7d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1164453001);
        this.settings.serializeToStream(outputSerializedData);
    }
}
