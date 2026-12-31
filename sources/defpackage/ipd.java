package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class ipd extends dpd {
    @Override
    public final String getName() {
        return "messages.stickerSetNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-738646805);
    }
}
