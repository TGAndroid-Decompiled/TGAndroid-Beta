package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class kcd extends TLMethod {
    private int flags;
    public int id;
    public TLRPC.InputPeer peer;
    public boolean pm_oneside;
    public boolean silent;
    public boolean unpin;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.updatePinnedMessage";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-760547348);
        int flag = TLObject.setFlag(this.flags, 1, this.silent);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.unpin);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.pm_oneside);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.id);
    }
}
