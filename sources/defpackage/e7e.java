package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class e7e extends TLMethod {
    public long amount;
    public String slug;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return vfd.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "payments.updateStarGiftOnchainPrice";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1035934769);
        outputSerializedData.writeString(this.slug);
        outputSerializedData.writeInt64(this.amount);
    }
}
