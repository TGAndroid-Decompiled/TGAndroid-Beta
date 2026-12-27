package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_account;
public final class csc extends TLMethod {
    public long bot_id;
    public String public_key;
    public String scope;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.authorizationForm.TLdeserialize(inputSerializedData, i, z);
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
