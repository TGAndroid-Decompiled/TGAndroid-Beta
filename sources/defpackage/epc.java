package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class epc extends TLObject {
    public static final int a = 0;
    public int count;
    public int date;
    public int max_msg_id;
    public int min_msg_id;

    @Override
    public final String getName() {
        return "searchResultsCalendarPeriod";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.date = inputSerializedData.readInt32(z);
        this.min_msg_id = inputSerializedData.readInt32(z);
        this.max_msg_id = inputSerializedData.readInt32(z);
        this.count = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-911191137);
        outputSerializedData.writeInt32(this.date);
        outputSerializedData.writeInt32(this.min_msg_id);
        outputSerializedData.writeInt32(this.max_msg_id);
        outputSerializedData.writeInt32(this.count);
    }
}
