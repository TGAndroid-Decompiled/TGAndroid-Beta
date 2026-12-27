package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class qwc extends TLMethod {
    public String code;
    private int flags;
    public TL_account.passwordInputSettings new_settings;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.auth_Authorization.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "auth.recoverPassword";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(923364464);
        int i = this.flags;
        if (this.new_settings != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.code);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.new_settings.serializeToStream(outputSerializedData);
        }
    }
}
