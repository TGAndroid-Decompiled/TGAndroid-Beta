package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class k8e extends TLMethod {
    public long gift_id;
    public int limit;
    public String offset;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return cid.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "payments.getCraftStarGifts";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-49947392);
        outputSerializedData.writeInt64(this.gift_id);
        outputSerializedData.writeString(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }
}
