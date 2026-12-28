package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class n5c extends l5c {
    public vxb payment_token;

    @Override
    public final String getName() {
        return "inputPaymentCredentialsGooglePay";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.payment_token = vxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1966921727);
        this.payment_token.serializeToStream(outputSerializedData);
    }
}
