package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class m5e extends TLMethod {
    public String phone;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        hid hidVar;
        if (2131196633 != i) {
            hidVar = null;
        } else {
            hidVar = new hid();
        }
        return (hid) TLObject.TLdeserialize("contacts.resolvedPeer", hidVar, inputSerializedData, i, z);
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
