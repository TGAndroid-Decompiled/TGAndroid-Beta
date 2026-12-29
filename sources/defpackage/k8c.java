package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class k8c extends j8c {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = g8c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.msg_id = inputSerializedData.readInt32(z);
        this.channel_id = inputSerializedData.readInt32(z);
    }
}
