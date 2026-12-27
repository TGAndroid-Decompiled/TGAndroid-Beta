package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class e4d extends TLMethod {
    public int flags;
    public boolean just_clear;
    public int max_date;
    public int max_id;
    public int min_date;
    public TLRPC.InputPeer peer;
    public boolean revoke;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_messages_affectedHistory.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.deleteHistory";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1332768214);
        int flag = TLObject.setFlag(this.flags, 1, this.just_clear);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.revoke);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.max_id);
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.min_date);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt32(this.max_date);
        }
    }
}
