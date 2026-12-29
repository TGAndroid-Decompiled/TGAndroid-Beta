package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class ccd extends acd {
    @Override
    public final String getName() {
        return "help.peerColorsNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(732034510);
    }
}
