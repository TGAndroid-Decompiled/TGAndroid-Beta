package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class koe extends TLMethod {
    public String client_id;
    public long session_id;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (1271436947 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (evd) TLObject.TLdeserialize("wallet.tonConnectChallenge", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "wallet.tonConnectRegisterKey";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(864800540);
        outputSerializedData.writeInt64(this.session_id);
        outputSerializedData.writeString(this.client_id);
    }
}
