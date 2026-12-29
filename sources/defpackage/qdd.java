package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class qdd extends odd {
    @Override
    public final String getName() {
        return "messages.chatsSlice";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.count = inputSerializedData.readInt32(z);
        this.chats = Vector.deserialize(inputSerializedData, new nfe((byte) 12), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1663561404);
        outputSerializedData.writeInt32(this.count);
        Vector.serialize(outputSerializedData, this.chats);
    }
}
