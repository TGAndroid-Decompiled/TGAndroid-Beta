package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class o1d extends n1d {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readInt32(z);
        this.completed_by = ubi.b(inputSerializedData.readInt64(z));
        this.date = inputSerializedData.readInt32(z);
    }
}
