package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class klc extends jlc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.chat_id = inputSerializedData.readInt32(z);
    }
}
