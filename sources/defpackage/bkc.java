package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.Vector;
public final class bkc extends akc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.blocks = Vector.deserialize(inputSerializedData, new rfe((byte) 1), z);
    }
}
