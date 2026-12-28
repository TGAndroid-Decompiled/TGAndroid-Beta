package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class toc extends roc {
    @Override
    public final String getName() {
        return "shareThemeBackdropsNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2050977279);
    }
}
