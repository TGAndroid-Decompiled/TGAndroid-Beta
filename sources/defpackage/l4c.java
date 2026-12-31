package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class l4c extends k4c {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = h4c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.msg_id = inputSerializedData.readInt32(z);
        this.channel_id = inputSerializedData.readInt32(z);
    }
}
