package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qed extends TLMethod {
    private int flags;
    public int limit;
    public String offset;
    public boolean order_by_date;
    public boolean order_by_revenue;
    public TLRPC.InputPeer peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-1261053863 != i) {
            tLObject = null;
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.suggested_bots = new ArrayList<>();
            tLObject2.users = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (dpc) TLObject.TLdeserialize("payments.suggestedStarRefBots", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "payments.getSuggestedStarRefBots";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(225134839);
        int flag = TLObject.setFlag(this.flags, 1, this.order_by_revenue);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.order_by_date);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }
}
