package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class jed extends hed {
    @Override
    public final String getName() {
        return "messages.emojiGroupsNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1874111879);
    }
}
