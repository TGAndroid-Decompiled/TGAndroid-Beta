package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class e8d extends c8d {
    @Override
    public final String getName() {
        return "feed.interestCategoriesNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2043617685);
    }
}
