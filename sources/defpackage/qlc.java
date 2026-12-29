package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class qlc extends plc {
    @Override
    public final String getName() {
        return "phoneCallDiscardReasonBusy";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-84416311);
    }
}
