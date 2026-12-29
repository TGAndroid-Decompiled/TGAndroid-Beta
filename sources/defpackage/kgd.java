package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class kgd extends igd {
    @Override
    public final String getName() {
        return "messages.savedReactionTagsNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2003084817);
    }
}
