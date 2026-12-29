package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class n1c extends l1c {
    public String token;

    @Override
    public final String getName() {
        return "emailVerificationGoogle";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.token = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-611279166);
        outputSerializedData.writeString(this.token);
    }
}
