package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class o4c extends n4c {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.chat_id = inputSerializedData.readInt32(z);
    }
}
