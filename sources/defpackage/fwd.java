package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class fwd extends TLMethod {
    public String token;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return k2d.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "contacts.importContactToken";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(318789512);
        outputSerializedData.writeString(this.token);
    }
}
