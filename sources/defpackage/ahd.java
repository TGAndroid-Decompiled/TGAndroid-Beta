package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ahd extends TLMethod {
    public TLRPC.InputGroupCall call;
    private int flags;
    public Boolean join_muted;
    public Boolean messages_enabled;
    public boolean reset_invite_hash;
    public Long send_paid_messages_stars;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "phone.toggleGroupCallSettings";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        boolean z2;
        outputSerializedData.writeInt32(-1757179150);
        int flag = TLObject.setFlag(this.flags, 2, this.reset_invite_hash);
        this.flags = flag;
        boolean z3 = false;
        if (this.join_muted != null) {
            z = true;
        } else {
            z = false;
        }
        int flag2 = TLObject.setFlag(flag, 1, z);
        this.flags = flag2;
        if (this.messages_enabled != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        int flag3 = TLObject.setFlag(flag2, 4, z2);
        this.flags = flag3;
        if (this.send_paid_messages_stars != null) {
            z3 = true;
        }
        int flag4 = TLObject.setFlag(flag3, 8, z3);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        this.call.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeBool(this.join_muted.booleanValue());
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeBool(this.messages_enabled.booleanValue());
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt64(this.send_paid_messages_stars.longValue());
        }
    }
}
