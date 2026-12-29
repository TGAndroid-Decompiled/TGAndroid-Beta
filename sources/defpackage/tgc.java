package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class tgc extends sgc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.period = inputSerializedData.readInt32(z);
    }
}
