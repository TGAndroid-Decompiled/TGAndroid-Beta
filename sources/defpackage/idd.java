package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class idd extends TLMethod {
    private int flags;
    public boolean hide_sender;
    public TLRPC.InputPeer peer;
    public String slug;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (1918612715 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (qoc) TLObject.TLdeserialize("payments.starGiftDepositPayload", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "payments.depositStarGift";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1063064929);
        int flag = TLObject.setFlag(this.flags, 1, this.hide_sender);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.slug);
    }
}
