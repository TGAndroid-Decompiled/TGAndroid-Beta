package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fwc extends TLMethod {
    public byte[] token;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_authorization.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "auth.acceptLoginToken";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-392909491);
        outputSerializedData.writeByteArray(this.token);
    }
}
