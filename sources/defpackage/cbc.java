package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class cbc extends bbc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.coordinates = vac.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.geo = t0c.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }
}
