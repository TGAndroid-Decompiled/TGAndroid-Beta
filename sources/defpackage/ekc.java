package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public class ekc extends dkc {
    int flags;

    @Override
    public final String getName() {
        return "premiumSubscriptionOption";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.current = TLObject.hasFlag(readInt32, 2);
        this.can_purchase_upgrade = TLObject.hasFlag(this.flags, 4);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.transaction = inputSerializedData.readString(z);
        }
        this.months = inputSerializedData.readInt32(z);
        this.currency = inputSerializedData.readString(z);
        this.amount = inputSerializedData.readInt64(z);
        this.bot_url = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.store_product = inputSerializedData.readString(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1596792306);
        int flag = TLObject.setFlag(this.flags, 2, this.current);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.can_purchase_upgrade);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.transaction);
        }
        outputSerializedData.writeInt32(this.months);
        outputSerializedData.writeString(this.currency);
        outputSerializedData.writeInt64(this.amount);
        outputSerializedData.writeString(this.bot_url);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.store_product);
        }
    }
}
