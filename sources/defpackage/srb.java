package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class srb extends rrb {
    @Override
    public final String getName() {
        return "businessAwayMessageScheduleAlways";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-910564679);
    }
}
