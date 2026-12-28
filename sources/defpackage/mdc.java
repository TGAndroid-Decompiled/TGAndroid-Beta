package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public final class mdc extends ldc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-17);
        this.flags = readInt32;
        this.recurring_init = TLObject.hasFlag(readInt32, 4);
        this.recurring_used = TLObject.hasFlag(this.flags, 8);
        this.currency = inputSerializedData.readString(z);
        this.total_amount = inputSerializedData.readInt64(z);
        this.payload = inputSerializedData.readByteArray(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.info = aic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.shipping_option_id = inputSerializedData.readString(z);
        }
        this.charge = yhc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }
}
