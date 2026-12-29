package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public class mcc extends lcc {
    public static final int constructor = 77522308;

    @Override
    public String getName() {
        return "invoice";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.test = TLObject.hasFlag(readInt32, 1);
        this.name_requested = TLObject.hasFlag(this.flags, 2);
        this.phone_requested = TLObject.hasFlag(this.flags, 4);
        this.email_requested = TLObject.hasFlag(this.flags, 8);
        this.shipping_address_requested = TLObject.hasFlag(this.flags, 16);
        this.flexible = TLObject.hasFlag(this.flags, 32);
        this.phone_to_provider = TLObject.hasFlag(this.flags, 64);
        this.email_to_provider = TLObject.hasFlag(this.flags, 128);
        this.recurring = TLObject.hasFlag(this.flags, 512);
        this.currency = inputSerializedData.readString(z);
        this.prices = Vector.deserialize(inputSerializedData, new nfe((byte) 15), z);
        if (TLObject.hasFlag(this.flags, 256)) {
            this.max_tip_amount = inputSerializedData.readInt64(z);
            this.suggested_tip_amounts = Vector.deserializeLong(inputSerializedData, z);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            this.terms_url = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            this.subscription_period = inputSerializedData.readInt32(z);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(77522308);
        int flag = TLObject.setFlag(this.flags, 1, this.test);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.name_requested);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.phone_requested);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.email_requested);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 16, this.shipping_address_requested);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 32, this.flexible);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 64, this.phone_to_provider);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, 128, this.email_to_provider);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, 512, this.recurring);
        this.flags = flag9;
        outputSerializedData.writeInt32(flag9);
        outputSerializedData.writeString(this.currency);
        Vector.serialize(outputSerializedData, this.prices);
        if (TLObject.hasFlag(this.flags, 256)) {
            outputSerializedData.writeInt64(this.max_tip_amount);
            Vector.serializeLong(outputSerializedData, this.suggested_tip_amounts);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            outputSerializedData.writeString(this.terms_url);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            outputSerializedData.writeInt32(this.subscription_period);
        }
    }
}
