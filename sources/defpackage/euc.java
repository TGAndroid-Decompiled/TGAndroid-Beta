package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class euc extends TLMethod {
    public String phone_number;
    public TLRPC.TL_codeSettings settings;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.auth_SentCode.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "account.sendVerifyPhoneCode";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1516022023);
        outputSerializedData.writeString(this.phone_number);
        this.settings.serializeToStream(outputSerializedData);
    }
}
