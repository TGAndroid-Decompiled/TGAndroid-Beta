package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class v9e extends TLMethod {
    public long amount;
    public int duration;
    public long random_id;
    public String slug;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return mid.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "payments.sendStarGiftOnchainOffer";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1250062274);
        outputSerializedData.writeString(this.slug);
        outputSerializedData.writeInt64(this.amount);
        outputSerializedData.writeInt32(this.duration);
        outputSerializedData.writeInt64(this.random_id);
    }
}
