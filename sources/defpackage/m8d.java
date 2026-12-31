package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class m8d extends g8d {
    @Override
    public final String getName() {
        return "updatesCombined";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.updates = Vector.deserialize(inputSerializedData, new zgc((byte) 26), z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
        this.chats = Vector.deserialize(inputSerializedData, new zgc((byte) 27), z);
        this.date = inputSerializedData.readInt32(z);
        this.seq_start = inputSerializedData.readInt32(z);
        this.seq = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1918567619);
        Vector.serialize(outputSerializedData, this.updates);
        Vector.serialize(outputSerializedData, this.users);
        Vector.serialize(outputSerializedData, this.chats);
        outputSerializedData.writeInt32(this.date);
        outputSerializedData.writeInt32(this.seq_start);
        outputSerializedData.writeInt32(this.seq);
    }
}
