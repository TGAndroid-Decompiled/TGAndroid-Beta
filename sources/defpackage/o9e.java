package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class o9e extends TLMethod {
    public byte[] data;
    public int msg_id;
    public h4c peer;
    public pdd query_type;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-1783156701 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (old) TLObject.TLdeserialize("messages.botWidgetQueryAnswer", tLObject, inputSerializedData, i, z);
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
