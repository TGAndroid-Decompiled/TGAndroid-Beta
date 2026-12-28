package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class d8c extends x7c {
    @Override
    public final String getName() {
        return "inputStickerSetEmojiGenericAnimations";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(80008398);
    }
}
