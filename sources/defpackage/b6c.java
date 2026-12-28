package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class b6c extends a6c {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = p5c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.msg_id = inputSerializedData.readInt32(z);
        this.user_id = inputSerializedData.readInt32(z);
    }
}
