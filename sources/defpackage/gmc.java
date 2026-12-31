package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.Vector;
public final class gmc extends fmc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags |= 4;
        this.num = inputSerializedData.readString(z);
        this.blocks = Vector.deserialize(inputSerializedData, new une((byte) 14), z);
    }
}
