package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class gnb extends fnb {
    @Override
    public final String getName() {
        return "businessAwayMessageScheduleAlways";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-910564679);
    }
}
