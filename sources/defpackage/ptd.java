package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class ptd extends TLMethod {
    public String phone;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        l7d l7dVar;
        if (2131196633 != i) {
            l7dVar = null;
        } else {
            l7dVar = new l7d();
        }
        return (l7d) TLObject.TLdeserialize("contacts.resolvedPeer", l7dVar, inputSerializedData, i, z);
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
