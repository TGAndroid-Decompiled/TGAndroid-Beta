package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class m2d extends l2d {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readInt64(z);
    }
}
