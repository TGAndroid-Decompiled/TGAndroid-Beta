package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class udc extends tdc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.coordinates = ndc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.geo = k3c.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }
}
