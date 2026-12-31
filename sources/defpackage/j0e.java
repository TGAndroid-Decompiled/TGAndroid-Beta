package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class j0e extends TLMethod {
    public r0c password;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return egd.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "auth.checkPassword";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-779399914);
        this.password.serializeToStream(outputSerializedData);
    }
}
