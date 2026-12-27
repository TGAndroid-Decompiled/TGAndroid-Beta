package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class red extends TLMethod {
    public String slug;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stars.TL_payments_uniqueStarGift.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "payments.getUniqueStarGift";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1583919758);
        outputSerializedData.writeString(this.slug);
    }
}
