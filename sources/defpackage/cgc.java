package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public class cgc extends aec {
    public String invoice_slug;
    public boolean recurring_used;

    @Override
    public final String getName() {
        return "messageActionPaymentSent";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.recurring_init = TLObject.hasFlag(readInt32, 4);
        this.recurring_used = TLObject.hasFlag(this.flags, 8);
        this.currency = inputSerializedData.readString(z);
        this.total_amount = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.invoice_slug = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.subscription_until_date = inputSerializedData.readInt32(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-970673810);
        int flag = TLObject.setFlag(this.flags, 4, this.recurring_init);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 8, this.recurring_used);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeString(this.currency);
        outputSerializedData.writeInt64(this.total_amount);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.invoice_slug);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeInt32(this.subscription_until_date);
        }
    }
}
