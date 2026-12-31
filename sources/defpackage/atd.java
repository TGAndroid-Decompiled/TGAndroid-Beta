package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class atd extends ysd {
    @Override
    public final String getName() {
        return "stories.albumsNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1448008427);
    }
}
