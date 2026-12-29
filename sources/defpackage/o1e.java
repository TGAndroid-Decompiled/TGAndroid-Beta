package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class o1e extends TLMethod {
    public long chat_id;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        jdd jddVar;
        if (-438840932 != i) {
            jddVar = null;
        } else {
            jddVar = new jdd();
        }
        return (jdd) TLObject.TLdeserialize("messages.chatFull", jddVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.getFullChat";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1364194508);
        outputSerializedData.writeInt64(this.chat_id);
    }
}
