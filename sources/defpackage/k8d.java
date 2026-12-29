package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class k8d extends TLObject {
    public String email_pattern;

    @Override
    public final String getName() {
        return "auth.passwordRecovery";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.email_pattern = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(326715557);
        outputSerializedData.writeString(this.email_pattern);
    }
}
