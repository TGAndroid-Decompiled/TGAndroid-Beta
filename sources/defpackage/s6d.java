package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class s6d extends a2d {
    @Override
    public final String getName() {
        return "updateRecentEmojiStatuses";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(821314523);
    }
}
