package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class fbc extends dbc {
    public long amount;
    public String currency;
    public sbc user_id;

    @Override
    public final String getName() {
        return "inputStorePaymentGiftPremium";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.user_id = sbc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.currency = inputSerializedData.readString(z);
        this.amount = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1634697192);
        this.user_id.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.currency);
        outputSerializedData.writeInt64(this.amount);
    }
}
