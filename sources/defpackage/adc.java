package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.VectorLegacy;
public final class adc extends zcc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.call = h4c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.users = VectorLegacy.deserialize_IntAsLong(inputSerializedData, z);
    }
}
