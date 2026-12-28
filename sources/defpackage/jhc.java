package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.Vector;
public final class jhc extends ihc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.blocks = Vector.deserialize(inputSerializedData, new vce((byte) 2), z);
    }
}
