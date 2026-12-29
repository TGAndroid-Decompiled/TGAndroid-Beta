package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class mbd extends kbd {
    @Override
    public final String getName() {
        return "help.countriesListNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1815339214);
    }
}
