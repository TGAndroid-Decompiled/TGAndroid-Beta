package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class i7d extends g7d {
    @Override
    public final String getName() {
        return "account.themesNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-199313886);
    }
}
