package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ntc extends TLMethod {
    public TLRPC.TL_codeSettings settings;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.auth_SentCode.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "account.requestSimBind";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1882636409);
        this.settings.serializeToStream(outputSerializedData);
    }
}
