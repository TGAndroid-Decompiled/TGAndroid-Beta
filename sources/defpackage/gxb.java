package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class gxb extends fxb {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readInt32(z);
    }
}
