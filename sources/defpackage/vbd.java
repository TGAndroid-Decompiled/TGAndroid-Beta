package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class vbd extends tbd {
    @Override
    public final String getName() {
        return "help.passportConfigNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1078332329);
    }
}
