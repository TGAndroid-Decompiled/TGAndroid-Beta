package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class n0e extends TLMethod {
    public String first_name;
    private int flags;
    public String last_name;
    public boolean no_joined_notifications;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return egd.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "auth.firebasePnvSignUp";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2017422166);
        int flag = TLObject.setFlag(this.flags, 1, this.no_joined_notifications);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.first_name);
        outputSerializedData.writeString(this.last_name);
    }
}
