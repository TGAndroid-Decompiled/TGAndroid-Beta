package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class urb extends rrb {
    @Override
    public final String getName() {
        return "businessAwayMessageScheduleOutsideWorkHours";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1007487743);
    }
}
