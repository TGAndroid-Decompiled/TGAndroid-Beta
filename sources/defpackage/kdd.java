package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class kdd extends jdd {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readInt64(z);
        this.date = inputSerializedData.readInt32(z);
    }
}
