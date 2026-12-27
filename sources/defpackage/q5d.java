package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class q5d extends TLMethod {
    public byte[] data;
    public int msg_id;
    public TLRPC.InputPeer peer;
    public qgc query_type;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-1783156701 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (zkc) TLObject.TLdeserialize("messages.botWidgetQueryAnswer", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.getBotWidgetQueryAnswer";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1549075833);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.msg_id);
        this.query_type.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.data);
    }
}
