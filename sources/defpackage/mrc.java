package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class mrc extends jrc {
    @Override
    public final String getName() {
        return "reportResultReported";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1917633461);
    }
}
