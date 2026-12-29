package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class hgd extends fgd {
    @Override
    public final String getName() {
        return "messages.savedGifsNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-402498398);
    }
}
