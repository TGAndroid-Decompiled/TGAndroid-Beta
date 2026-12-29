package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class f6d extends d6d {
    @Override
    public final String getName() {
        return "account.emojiStatusesNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-796072379);
    }
}
