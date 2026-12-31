package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class ecc extends gac {
    public long bot_id;

    @Override
    public final String getName() {
        return "messageActionManagedBotCreated";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.bot_id = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(375414334);
        outputSerializedData.writeInt64(this.bot_id);
    }
}
