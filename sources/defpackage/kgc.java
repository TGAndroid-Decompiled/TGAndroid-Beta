package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class kgc extends mfc {
    public ArrayList<m1d> completions = new ArrayList<>();
    public q1d todo;

    @Override
    public final String getName() {
        return "messageMediaToDo";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        q1d q1dVar;
        this.flags = inputSerializedData.readInt32(z);
        int readInt32 = inputSerializedData.readInt32(z);
        if (1236871718 != readInt32) {
            q1dVar = null;
        } else {
            q1dVar = new q1d();
        }
        this.todo = (q1d) TLObject.TLdeserialize("todoList", q1dVar, inputSerializedData, readInt32, z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.completions = Vector.deserialize(inputSerializedData, new nkb((byte) 28), z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1974226924);
        outputSerializedData.writeInt32(this.flags);
        this.todo.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            Vector.serialize(outputSerializedData, this.completions);
        }
    }
}
