package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class j2c extends g2c {
    public h7c purpose;

    @Override
    public final String getName() {
        return "inputInvoicePremiumAuthCode";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.purpose = h7c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1048049172);
        this.purpose.serializeToStream(outputSerializedData);
    }
}
