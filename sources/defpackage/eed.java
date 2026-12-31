package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class eed extends ced {
    public String email;
    public ngd sent_code;

    @Override
    public final String getName() {
        return "account.emailVerifiedLogin";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.email = inputSerializedData.readString(z);
        this.sent_code = ngd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-507835039);
        outputSerializedData.writeString(this.email);
        this.sent_code.serializeToStream(outputSerializedData);
    }
}
