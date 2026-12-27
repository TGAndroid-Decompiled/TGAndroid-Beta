package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
public final class nhd extends TLMethod {
    public TLRPC.InputChannel channel;
    public boolean dark;
    private int flags;
    public int msg_id;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stats.TL_messageStats.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "stats.getMessageStats";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1226791947);
        int flag = TLObject.setFlag(this.flags, 1, this.dark);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.channel.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.msg_id);
    }
}
