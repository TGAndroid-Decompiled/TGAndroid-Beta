package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class g5d extends f5d {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readInt64(z);
    }
}
