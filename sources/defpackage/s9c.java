package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class s9c extends TLObject {
    public long event_id;

    @Override
    public final String getName() {
        return "tonConnectNextEventId";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.event_id = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1478780131);
        outputSerializedData.writeInt64(this.event_id);
    }
}
