package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class v1c extends s1c {
    @Override
    public final String getName() {
        return "businessAwayMessageScheduleOutsideWorkHours";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1007487743);
    }
}
