package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class f7c extends c7c {
    public dbc purpose;

    @Override
    public final String getName() {
        return "inputInvoicePremiumAuthCode";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.purpose = dbc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1048049172);
        this.purpose.serializeToStream(outputSerializedData);
    }
}
