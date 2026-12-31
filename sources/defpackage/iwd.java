package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class iwd extends TLMethod {
    public long bot_id;
    public String public_key;
    public String scope;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        tdd tddVar;
        if (-1389486888 != i) {
            tddVar = null;
        } else {
            tddVar = new tdd();
        }
        return (tdd) TLObject.TLdeserialize("account.authorizationForm", tddVar, inputSerializedData, i, z);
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
