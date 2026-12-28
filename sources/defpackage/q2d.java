package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class q2d extends p2d {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readInt64(z);
        this.date = inputSerializedData.readInt32(z);
    }
}
