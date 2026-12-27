package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class n1d extends TLMethod {
    private int flags;
    public String referer;
    public String username;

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
