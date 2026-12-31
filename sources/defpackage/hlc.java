package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.Vector;
public final class hlc extends glc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.items = Vector.deserialize(inputSerializedData, new zgc((byte) 3), z);
    }
}
