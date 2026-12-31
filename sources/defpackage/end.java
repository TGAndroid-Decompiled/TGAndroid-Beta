package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class end extends cnd {
    @Override
    public final String getName() {
        return "messages.foundStickerSetsNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(223655517);
    }
}
