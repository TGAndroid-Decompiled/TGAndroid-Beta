package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class boc extends aoc {
    @Override
    public final String getName() {
        return "phoneCallDiscardReasonBusy";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-84416311);
    }
}
