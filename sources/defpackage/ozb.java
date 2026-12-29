package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class ozb extends nzb {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readInt32(z);
    }
}
