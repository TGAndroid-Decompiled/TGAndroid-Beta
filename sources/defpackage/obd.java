package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public final class obd extends nbd {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.isDefault = TLObject.hasFlag(readInt32, 2);
        this.dark = TLObject.hasFlag(this.flags, 16);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.settings = jbd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }
}
