package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class lkd extends TLMethod {
    public long bot_id;
    public String public_key;
    public String scope;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        x2d x2dVar;
        if (-1389486888 != i) {
            x2dVar = null;
        } else {
            x2dVar = new x2d();
        }
        return (x2d) TLObject.TLdeserialize("account.authorizationForm", x2dVar, inputSerializedData, i, z);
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
