package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class uvc extends zsc {
    public int id;
    public long random_id;

    @Override
    public final String getName() {
        return "updateMessageID";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readInt32(z);
        this.random_id = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1318109142);
        outputSerializedData.writeInt32(this.id);
        outputSerializedData.writeInt64(this.random_id);
    }
}
