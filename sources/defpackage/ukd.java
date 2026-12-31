package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class ukd extends skd {
    @Override
    public final String getName() {
        return "help.timezonesListNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1761146676);
    }
}
