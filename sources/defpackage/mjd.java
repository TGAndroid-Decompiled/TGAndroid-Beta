package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class mjd extends kjd {
    @Override
    public final String getName() {
        return "help.noAppUpdate";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1000708810);
    }
}
