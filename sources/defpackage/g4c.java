package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class g4c extends d4c {
    @Override
    public final String getName() {
        return "inputPaymentCredentialsSaved";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readString(z);
        this.tmp_password = inputSerializedData.readByteArray(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1056001329);
        outputSerializedData.writeString(this.id);
        outputSerializedData.writeByteArray(this.tmp_password);
    }
}
