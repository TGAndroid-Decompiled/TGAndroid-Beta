package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class p0e extends TLMethod {
    public int limit;
    public long max_id;
    public sbc user_id;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return odd.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.getCommonChats";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-468934396);
        this.user_id.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.max_id);
        outputSerializedData.writeInt32(this.limit);
    }
}
