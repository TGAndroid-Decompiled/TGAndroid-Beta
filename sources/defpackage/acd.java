package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class acd extends TLMethod {
    public int flags;
    public int msg_id;
    public TLRPC.InputPeer peer;
    public boolean reject;
    public String reject_comment;
    public int schedule_date;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.toggleSuggestedPostApproval";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-2130229924);
        int flag = TLObject.setFlag(this.flags, 2, this.reject);
        this.flags = flag;
        if (this.reject_comment != null) {
            z = true;
        } else {
            z = false;
        }
        int flag2 = TLObject.setFlag(flag, 4, z);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.msg_id);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.schedule_date);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.reject_comment);
        }
    }
}
