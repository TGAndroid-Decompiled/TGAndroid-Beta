package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class m1d extends TLMethod {
    public String phone;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        ijc ijcVar;
        if (2131196633 != i) {
            ijcVar = null;
        } else {
            ijcVar = new ijc();
        }
        return (ijc) TLObject.TLdeserialize("contacts.resolvedPeer", ijcVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "contacts.resolvePhone";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1963375804);
        outputSerializedData.writeString(this.phone);
    }
}
