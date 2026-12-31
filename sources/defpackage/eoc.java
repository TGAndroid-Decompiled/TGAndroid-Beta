package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class eoc extends aoc {
    @Override
    public final String getName() {
        return "phoneCallDiscardReasonMissed";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2048646399);
    }
}
