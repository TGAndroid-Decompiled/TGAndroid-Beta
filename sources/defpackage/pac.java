package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class pac extends oac {
    @Override
    public final String getName() {
        return "inputStickerSetAnimatedEmoji";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(42402760);
    }
}
