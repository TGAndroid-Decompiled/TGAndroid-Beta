package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.VectorLegacy;
public final class kec extends jec {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.users = VectorLegacy.deserialize_IntAsLong(inputSerializedData, z);
    }
}
