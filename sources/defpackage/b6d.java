package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class b6d extends a6d {
    public String email;

    @Override
    public final String getName() {
        return "account.emailVerified";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.email = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(731303195);
        outputSerializedData.writeString(this.email);
    }
}
