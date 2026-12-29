package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class pdc extends odc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.x = inputSerializedData.readDouble(z);
        this.y = inputSerializedData.readDouble(z);
        this.w = inputSerializedData.readDouble(z);
        this.h = inputSerializedData.readDouble(z);
        this.rotation = inputSerializedData.readDouble(z);
    }
}
