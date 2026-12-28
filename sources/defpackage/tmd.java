package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class tmd extends TLMethod {
    private int flags;
    public p5c parent_peer;
    public boolean refund_charged;
    public boolean require_payment;
    public b9c user_id;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLEnumObject.TLdeserialize(inputSerializedData, i, z, new dhd((byte) 14));
    }

    @Override
    public final String getName() {
        return "account.toggleNoPaidMessagesException";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-30483850);
        boolean z = true;
        int flag = TLObject.setFlag(this.flags, 1, this.refund_charged);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.require_payment);
        this.flags = flag2;
        if (this.parent_peer == null) {
            z = false;
        }
        int flag3 = TLObject.setFlag(flag2, 2, z);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.parent_peer.serializeToStream(outputSerializedData);
        }
        this.user_id.serializeToStream(outputSerializedData);
    }
}
