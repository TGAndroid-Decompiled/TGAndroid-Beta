package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class b4d extends a2d {
    public int chat_id;
    public int date;
    public int max_date;

    @Override
    public final String getName() {
        return "updateEncryptedMessagesRead";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.chat_id = inputSerializedData.readInt32(z);
        this.max_date = inputSerializedData.readInt32(z);
        this.date = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(956179895);
        outputSerializedData.writeInt32(this.chat_id);
        outputSerializedData.writeInt32(this.max_date);
        outputSerializedData.writeInt32(this.date);
    }
}
