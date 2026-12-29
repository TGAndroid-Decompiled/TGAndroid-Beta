package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class kwd extends TLMethod {
    public String phone;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        fad fadVar;
        if (2131196633 != i) {
            fadVar = null;
        } else {
            fadVar = new fad();
        }
        return (fad) TLObject.TLdeserialize("contacts.resolvedPeer", fadVar, inputSerializedData, i, z);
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
