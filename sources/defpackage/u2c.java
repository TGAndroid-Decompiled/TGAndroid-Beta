package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class u2c extends s2c {
    public String phone_code_hash;
    public String phone_number;

    @Override
    public final String getName() {
        return "emailVerifyPurposeLoginSetup";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.phone_number = inputSerializedData.readString(z);
        this.phone_code_hash = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1128644211);
        outputSerializedData.writeString(this.phone_number);
        outputSerializedData.writeString(this.phone_code_hash);
    }
}
