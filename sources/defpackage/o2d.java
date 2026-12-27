package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_fragment;
public final class o2d extends TLMethod {
    public e4c collectible;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_fragment.TL_collectibleInfo.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "fragment.getCollectibleInfo";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1105295942);
        this.collectible.serializeToStream(outputSerializedData);
    }
}
