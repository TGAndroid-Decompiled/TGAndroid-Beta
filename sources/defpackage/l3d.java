package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class l3d extends TLMethod {
    public long chat_id;
    public int fwd_limit;
    public TLRPC.InputUser user_id;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return kmc.a(inputSerializedData, i, z);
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
