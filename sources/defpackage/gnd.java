package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class gnd extends TLMethod {
    public long bot_id;
    public String public_key;
    public String scope;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        r5d r5dVar;
        if (-1389486888 != i) {
            r5dVar = null;
        } else {
            r5dVar = new r5d();
        }
        return (r5d) TLObject.TLdeserialize("account.authorizationForm", r5dVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "account.getAuthorizationForm";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1456907910);
        outputSerializedData.writeInt64(this.bot_id);
        outputSerializedData.writeString(this.scope);
        outputSerializedData.writeString(this.public_key);
    }
}
