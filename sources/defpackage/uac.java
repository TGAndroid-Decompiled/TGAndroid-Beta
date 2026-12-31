package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.VectorLegacy;
public final class uac extends tac {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.title = inputSerializedData.readString(z);
        this.users = VectorLegacy.deserialize_IntAsLong(inputSerializedData, z);
    }
}
