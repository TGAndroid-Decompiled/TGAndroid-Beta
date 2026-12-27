package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class b7c extends a7c {
    public int forwards;
    public int msg_id;
    public int reactions;
    public int views;

    @Override
    public final String getName() {
        return "postInteractionCountersMessage";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.msg_id = inputSerializedData.readInt32(z);
        this.views = inputSerializedData.readInt32(z);
        this.forwards = inputSerializedData.readInt32(z);
        this.reactions = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-419066241);
        outputSerializedData.writeInt32(this.msg_id);
        outputSerializedData.writeInt32(this.views);
        outputSerializedData.writeInt32(this.forwards);
        outputSerializedData.writeInt32(this.reactions);
    }
}
