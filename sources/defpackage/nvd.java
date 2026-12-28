package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class nvd extends TLMethod {
    public long chat_id;
    public int fwd_limit;
    public b9c user_id;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return kcd.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.addChatUser";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-876162809);
        outputSerializedData.writeInt64(this.chat_id);
        this.user_id.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.fwd_limit);
    }
}
