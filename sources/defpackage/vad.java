package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class vad extends TLMethod {
    public int button_id;
    public int flags;
    public int msg_id;
    public TLRPC.InputPeer peer;
    public ArrayList<TLRPC.InputPeer> requested_peers = new ArrayList<>();
    public String webapp_req_id;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.sendBotRequestedPeer";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(1818030759);
        int i = this.flags;
        if (this.webapp_req_id != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 2, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.msg_id);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.webapp_req_id);
        }
        outputSerializedData.writeInt32(this.button_id);
        Vector.serialize(outputSerializedData, this.requested_peers);
    }
}
