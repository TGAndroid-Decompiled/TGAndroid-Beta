package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class ioc extends goc {
    public String url;

    @Override
    public final String getName() {
        return "payments.paymentVerificationNeeded";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.url = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-666824391);
        outputSerializedData.writeString(this.url);
    }
}
