package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class oyb extends lyb {
    @Override
    public final String getName() {
        return "geoPointEmpty";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(286776671);
    }
}
