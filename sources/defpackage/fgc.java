package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public final class fgc extends cgc {
    public final byte a;

    public fgc(byte b) {
        this.a = b;
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.currency = inputSerializedData.readString(z);
                this.total_amount = inputSerializedData.readInt64(z);
                return;
            default:
                int readInt32 = inputSerializedData.readInt32(z) & (-17);
                this.flags = readInt32;
                this.recurring_init = TLObject.hasFlag(readInt32, 4);
                this.recurring_used = TLObject.hasFlag(this.flags, 8);
                this.currency = inputSerializedData.readString(z);
                this.total_amount = inputSerializedData.readInt64(z);
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.invoice_slug = inputSerializedData.readString(z);
                    return;
                }
                return;
        }
    }
}
