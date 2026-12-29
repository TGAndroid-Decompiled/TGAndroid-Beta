package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class m0e extends TLMethod {
    public byte[] data;
    public int msg_id;
    public g8c peer;
    public n5d query_type;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-1783156701 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (hdd) TLObject.TLdeserialize("messages.botWidgetQueryAnswer", tLObject, inputSerializedData, i, z);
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
