package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class s6c extends q6c {
    @Override
    public final String getName() {
        return "inputStickerSetAnimatedEmoji";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(42402760);
    }
}
