package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class ipc extends hpc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readInt64(z);
        int readInt32 = inputSerializedData.readInt32(z) & (-8177);
        this.flags = readInt32;
        this.closed = TLObject.hasFlag(readInt32, 1);
        this.public_voters = TLObject.hasFlag(this.flags, 2);
        this.multiple_choice = TLObject.hasFlag(this.flags, 4);
        this.quiz = TLObject.hasFlag(this.flags, 8);
        this.question = toe.a(inputSerializedData.readString(z));
        this.answers = Vector.deserialize(inputSerializedData, new v8f((byte) 7), z);
    }
}
