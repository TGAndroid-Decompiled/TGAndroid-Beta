package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class v0c extends t0c {
    @Override
    public final String getName() {
        return "geoPointEmpty";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(286776671);
    }
}
