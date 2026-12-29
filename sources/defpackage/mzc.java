package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class mzc extends rvc {
    public olc phone_call;

    @Override
    public final String getName() {
        return "updatePhoneCall";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.phone_call = olc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1425052898);
        this.phone_call.serializeToStream(outputSerializedData);
    }
}
