package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cuc extends TLMethod {
    public String hash;
    public TLRPC.TL_codeSettings settings;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.auth_SentCode.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "account.sendConfirmPhoneCode";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(457157256);
        outputSerializedData.writeString(this.hash);
        this.settings.serializeToStream(outputSerializedData);
    }
}
