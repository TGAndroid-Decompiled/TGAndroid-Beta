package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class ped extends TLMethod {
    public boolean ascending;
    private int flags;
    public boolean inbound;
    public int limit;
    public String offset;
    public boolean outbound;
    public TLRPC.InputPeer peer;
    public String subscription_id;
    public boolean ton;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stars.StarsStatus.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "payments.getStarsTransactions";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1775912279);
        boolean z = true;
        int flag = TLObject.setFlag(this.flags, 1, this.inbound);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.outbound);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.ascending);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 16, this.ton);
        this.flags = flag4;
        if (this.subscription_id == null) {
            z = false;
        }
        int flag5 = TLObject.setFlag(flag4, 8, z);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.subscription_id);
        }
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }
}
