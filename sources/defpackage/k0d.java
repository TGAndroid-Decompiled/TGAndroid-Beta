package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class k0d extends rvc {
    @Override
    public final String getName() {
        return "updateRecentEmojiStatuses";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(821314523);
    }
}
