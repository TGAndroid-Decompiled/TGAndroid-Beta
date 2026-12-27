package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_feed;
public final class d2d extends TLMethod {
    public long hash;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_feed.InterestCategories.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "feed.getInterestCategories";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1166402118);
        outputSerializedData.writeInt64(this.hash);
    }
}
