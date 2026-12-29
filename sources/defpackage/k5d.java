package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class k5d extends j5d {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readInt64(z);
        this.date = inputSerializedData.readInt32(z);
    }
}
