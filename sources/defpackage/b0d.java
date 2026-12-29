package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class b0d extends rvc {
    @Override
    public final String getName() {
        return "updateReadFeaturedEmojiStickers";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-78886548);
    }
}
