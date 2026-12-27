package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class t7c extends TLObject {
    public static final int a = 0;
    public int date;
    public int msg_id;
    public int offset;

    @Override
    public final String getName() {
        return "searchResultPosition";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.msg_id = inputSerializedData.readInt32(z);
        this.date = inputSerializedData.readInt32(z);
        this.offset = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2137295719);
        outputSerializedData.writeInt32(this.msg_id);
        outputSerializedData.writeInt32(this.date);
        outputSerializedData.writeInt32(this.offset);
    }
}
