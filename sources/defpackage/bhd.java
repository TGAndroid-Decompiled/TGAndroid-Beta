package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class bhd extends ngd {
    public long amount;
    public String currency;
    public int premium_days;
    public String store_product;
    public String support_email_address;
    public String support_email_subject;

    @Override
    public final String getName() {
        return "auth.sentCodePaymentRequired";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.store_product = inputSerializedData.readString(z);
        this.phone_code_hash = inputSerializedData.readString(z);
        this.support_email_address = inputSerializedData.readString(z);
        this.support_email_subject = inputSerializedData.readString(z);
        this.premium_days = inputSerializedData.readInt32(z);
        this.currency = inputSerializedData.readString(z);
        this.amount = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-125665601);
        outputSerializedData.writeString(this.store_product);
        outputSerializedData.writeString(this.phone_code_hash);
        outputSerializedData.writeString(this.support_email_address);
        outputSerializedData.writeString(this.support_email_subject);
        outputSerializedData.writeInt32(this.premium_days);
        outputSerializedData.writeString(this.currency);
        outputSerializedData.writeInt64(this.amount);
    }
}
