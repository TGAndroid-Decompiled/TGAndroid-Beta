package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class vad extends uad {
    @Override
    public final String getName() {
        return "messages.chats";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.chats = Vector.deserialize(inputSerializedData, new wbe((byte) 13), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1694474197);
        Vector.serialize(outputSerializedData, this.chats);
    }
}
