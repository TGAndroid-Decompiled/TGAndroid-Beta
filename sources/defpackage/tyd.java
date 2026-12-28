package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class tyd extends TLMethod {
    public long chat_id;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        pad padVar;
        if (-438840932 != i) {
            padVar = null;
        } else {
            padVar = new pad();
        }
        return (pad) TLObject.TLdeserialize("messages.chatFull", padVar, inputSerializedData, i, z);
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
