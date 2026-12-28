package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class a1d extends z0d {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readInt32(z);
    }
}
