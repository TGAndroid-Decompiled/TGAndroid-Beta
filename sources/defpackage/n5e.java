package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class n5e extends TLMethod {
    private int flags;
    public String referer;
    public String username;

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
        return "contacts.resolveUsername";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(1918565308);
        int i = this.flags;
        if (this.referer != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.username);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.referer);
        }
    }
}
