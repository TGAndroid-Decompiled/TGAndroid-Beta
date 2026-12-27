package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fgd extends TLMethod {
    private int flags;
    public boolean live_story;
    public TLRPC.InputPeer peer;
    public boolean revoke;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (767505458 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (ipc) TLObject.TLdeserialize("phone.groupCallStreamRtmpUrl", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "phone.getGroupCallStreamRtmpUrl";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1525991226);
        int flag = TLObject.setFlag(this.flags, 1, this.live_story);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeBool(this.revoke);
    }
}
