package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class f2d extends y1d {
    @Override
    public final String getName() {
        return "updatesTooLong";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-484987010);
    }
}
