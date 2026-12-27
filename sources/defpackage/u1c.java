package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class u1c extends s1c {
    public int end_date;
    public int start_date;

    @Override
    public final String getName() {
        return "businessAwayMessageScheduleCustom";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.start_date = inputSerializedData.readInt32(z);
        this.end_date = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-867328308);
        outputSerializedData.writeInt32(this.start_date);
        outputSerializedData.writeInt32(this.end_date);
    }
}
