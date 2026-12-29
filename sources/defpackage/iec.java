package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class iec extends hec {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.title = inputSerializedData.readString(z);
        this.chat_id = inputSerializedData.readInt32(z);
    }
}
