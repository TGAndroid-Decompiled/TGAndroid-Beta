package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class bec extends aec {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.period = inputSerializedData.readInt32(z);
    }
}
