package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class kdd extends TLMethod {
    private int flags;
    public String link;
    public TLRPC.InputPeer peer;
    public boolean revoked;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return boc.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "payments.editConnectedStarRefBot";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-453204829);
        int flag = TLObject.setFlag(this.flags, 1, this.revoked);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.link);
    }
}
