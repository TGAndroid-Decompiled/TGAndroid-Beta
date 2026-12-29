package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class p0d extends rvc {
    @Override
    public final String getName() {
        return "updateSavedReactionTags";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(969307186);
    }
}
