package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class fzc extends TLObject {
    public int max_date;
    public int min_date;

    @Override
    public final String getName() {
        return "statsDateRangeDays";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.min_date = inputSerializedData.readInt32(z);
        this.max_date = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1237848657);
        outputSerializedData.writeInt32(this.min_date);
        outputSerializedData.writeInt32(this.max_date);
    }
}
