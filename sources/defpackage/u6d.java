package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class u6d extends a2d {
    @Override
    public final String getName() {
        return "updateRecentStickers";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1706939360);
    }
}
