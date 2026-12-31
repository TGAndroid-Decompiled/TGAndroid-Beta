package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class h1d extends c1d {
    @Override
    public final String getName() {
        return "themeDocumentNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1211967244);
    }
}
