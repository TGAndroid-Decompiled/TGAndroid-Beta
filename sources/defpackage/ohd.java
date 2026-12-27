package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ohd extends TLMethod {
    public boolean dark;
    private int flags;
    public int msg_id;
    public TLRPC.InputPeer peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (697941741 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (rpc) TLObject.TLdeserialize("stats.pollStats", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "stats.getPollStats";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1031931288);
        int flag = TLObject.setFlag(this.flags, 1, this.dark);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.msg_id);
    }
}
