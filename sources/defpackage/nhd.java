package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class nhd extends lhd {
    @Override
    public final String getName() {
        return "stories.albumsNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1448008427);
    }
}
