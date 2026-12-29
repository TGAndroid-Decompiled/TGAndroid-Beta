package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class e2e extends TLMethod {
    public int msg_id;
    public g8c peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (1001931436 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (wjc) TLObject.TLdeserialize("outboxReadDate", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.getOutboxReadDate";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1941176739);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.msg_id);
    }
}
