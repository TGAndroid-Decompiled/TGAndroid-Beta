package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class r0d extends rvc {
    public l8d sent_code;

    @Override
    public final String getName() {
        return "updateSentPhoneCode";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.sent_code = l8d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1347068303);
        this.sent_code.serializeToStream(outputSerializedData);
    }
}
