package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.VectorLegacy;
public final class sbc extends rbc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.users = VectorLegacy.deserialize_IntAsLong(inputSerializedData, z);
    }
}
