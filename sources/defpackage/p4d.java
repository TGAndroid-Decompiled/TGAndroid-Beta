package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class p4d extends TLMethod {
    public TLRPC.InputPeer peer;
    public int top_msg_id;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_messages_affectedHistory.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.deleteTopicHistory";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-763269360);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.top_msg_id);
    }
}
