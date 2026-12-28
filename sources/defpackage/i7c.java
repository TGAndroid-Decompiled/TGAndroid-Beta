package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class i7c extends f7c {
    public int msg_id;

    @Override
    public final String getName() {
        return "inputSavedStarGiftUser";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.msg_id = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1764202389);
        outputSerializedData.writeInt32(this.msg_id);
    }
}
