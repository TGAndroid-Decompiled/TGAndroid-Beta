package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qbc extends x9c {
    private int flags;
    public TLRPC.DialogPeer peer;
    public TLRPC.Peer saved_peer_id;
    public boolean unread;

    @Override
    public final String getName() {
        return "updateDialogUnreadMark";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.unread = TLObject.hasFlag(readInt32, 1);
        this.peer = TLRPC.DialogPeer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.saved_peer_id = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1235684802);
        boolean z = true;
        int flag = TLObject.setFlag(this.flags, 1, this.unread);
        this.flags = flag;
        if (this.saved_peer_id == null) {
            z = false;
        }
        int flag2 = TLObject.setFlag(flag, 2, z);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.saved_peer_id.serializeToStream(outputSerializedData);
        }
    }
}
