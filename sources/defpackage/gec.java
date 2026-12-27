package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class gec extends x9c {
    @Override
    public final String getName() {
        return "updateReadFeaturedEmojiStickers";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-78886548);
    }
}
