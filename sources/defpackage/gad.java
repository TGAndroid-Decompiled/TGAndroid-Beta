package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class gad extends fad {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readInt32(z);
    }
}
