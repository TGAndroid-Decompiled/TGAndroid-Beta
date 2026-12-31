package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class n8d extends g8d {
    @Override
    public final String getName() {
        return "updatesTooLong";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-484987010);
    }
}
