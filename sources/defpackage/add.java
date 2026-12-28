package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class add extends ycd {
    @Override
    public final String getName() {
        return "messages.quickRepliesNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1603398491);
    }
}
