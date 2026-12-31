package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class qce extends TLMethod {
    public long hash;
    public int msg_id;
    public h4c peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return upd.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.getWidgetPublicData";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1875194241);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.msg_id);
        outputSerializedData.writeInt64(this.hash);
    }
}
