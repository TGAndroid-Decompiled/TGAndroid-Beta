package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.Vector;
public final class e3c extends d3c {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.stars_amount = inputSerializedData.readInt64(z);
        this.extended_media = Vector.deserialize(inputSerializedData, new nkb((byte) 14), z);
    }
}
