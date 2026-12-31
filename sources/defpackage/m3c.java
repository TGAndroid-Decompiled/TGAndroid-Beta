package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class m3c extends v2c {
    public q1d todo;

    @Override
    public final String getName() {
        return "inputMediaTodo";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        q1d q1dVar;
        int readInt32 = inputSerializedData.readInt32(z);
        if (1236871718 != readInt32) {
            q1dVar = null;
        } else {
            q1dVar = new q1d();
        }
        this.todo = (q1d) TLObject.TLdeserialize("todoList", q1dVar, inputSerializedData, readInt32, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1614454818);
        this.todo.serializeToStream(outputSerializedData);
    }
}
