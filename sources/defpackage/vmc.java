package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class vmc extends tmc {
    @Override
    public final String getName() {
        return "messages.reactionsNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1334846497);
    }
}
