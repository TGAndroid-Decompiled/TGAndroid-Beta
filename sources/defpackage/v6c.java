package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class v6c extends q6c {
    @Override
    public final String getName() {
        return "inputStickerSetEmojiChannelDefaultStatuses";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1232373075);
    }
}
