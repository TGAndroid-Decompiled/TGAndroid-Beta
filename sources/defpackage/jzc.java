package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class jzc extends ezc {
    @Override
    public final String getName() {
        return "updates";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.updates = Vector.deserialize(inputSerializedData, new vsc((byte) 6), z);
        this.users = Vector.deserialize(inputSerializedData, new wbe((byte) 6), z);
        this.chats = Vector.deserialize(inputSerializedData, new wbe((byte) 13), z);
        this.date = inputSerializedData.readInt32(z);
        this.seq = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1957577280);
        Vector.serialize(outputSerializedData, this.updates);
        Vector.serialize(outputSerializedData, this.users);
        Vector.serialize(outputSerializedData, this.chats);
        outputSerializedData.writeInt32(this.date);
        outputSerializedData.writeInt32(this.seq);
    }
}
