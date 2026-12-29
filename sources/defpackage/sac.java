package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class sac extends oac {
    @Override
    public final String getName() {
        return "inputStickerSetEmojiDefaultStatuses";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(701560302);
    }
}
