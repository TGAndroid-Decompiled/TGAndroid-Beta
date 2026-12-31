package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class s8c extends q8c {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-2049);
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
        this.prices = Vector.deserialize(inputSerializedData, new nkb((byte) 20), z);
        if (TLObject.hasFlag(this.flags, 256)) {
            this.max_tip_amount = inputSerializedData.readInt64(z);
            this.suggested_tip_amounts = Vector.deserializeLong(inputSerializedData, z);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            this.terms_url = inputSerializedData.readString(z);
        }
    }
}
