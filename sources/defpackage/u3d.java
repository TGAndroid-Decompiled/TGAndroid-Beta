package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class u3d extends t3d {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readInt32(z);
    }
}
