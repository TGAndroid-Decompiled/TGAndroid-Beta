package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class rec extends x9c {
    @Override
    public final String getName() {
        return "updateRecentStickers";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1706939360);
    }
}
