package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.Vector;
public final class vlb extends rlb {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags |= 15;
        this.user_id = inputSerializedData.readInt64(z);
        this.description = inputSerializedData.readString(z);
        this.commands = Vector.deserialize(inputSerializedData, new nkb((byte) 2), z);
        this.menu_button = tmb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }
}
