package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public class hec extends aec {
    @Override
    public final String getName() {
        return "messageActionChannelMigrateFrom";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.title = inputSerializedData.readString(z);
        this.chat_id = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-365344535);
        outputSerializedData.writeString(this.title);
        outputSerializedData.writeInt64(this.chat_id);
    }
}
