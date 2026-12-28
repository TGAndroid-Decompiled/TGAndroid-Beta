package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class svc extends zsc {
    public long bot_id;
    public int qts;
    public long user_id;

    @Override
    public final String getName() {
        return "updateManagedBot";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.user_id = inputSerializedData.readInt64(z);
        this.bot_id = inputSerializedData.readInt64(z);
        this.qts = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1216408986);
        outputSerializedData.writeInt64(this.user_id);
        outputSerializedData.writeInt64(this.bot_id);
        outputSerializedData.writeInt32(this.qts);
    }
}
