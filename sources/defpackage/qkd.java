package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_wallet;
public final class qkd extends TLMethod {
    public String dapp_client_id;
    public String manifest_url;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_wallet.tonConnectSession.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "wallet.tonConnectCreateSession";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-862777274);
        outputSerializedData.writeString(this.dapp_client_id);
        outputSerializedData.writeString(this.manifest_url);
    }
}
