package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public final class g1c extends f1c {
    public final byte a;

    public g1c(byte b) {
        this.a = b;
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                int readInt32 = inputSerializedData.readInt32(z) & (-3);
                this.flags = readInt32;
                if (TLObject.hasFlag(readInt32, 1)) {
                    this.date = inputSerializedData.readInt32(z);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void a(InputSerializedData inputSerializedData, boolean z) {
    }
}
