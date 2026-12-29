package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class ucd extends scd {
    @Override
    public final String getName() {
        return "messages.allStickersNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-395967805);
    }
}
