package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class dgc extends agc {
    public final byte a;

    public dgc(byte b) {
        this.a = b;
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                int readInt32 = (inputSerializedData.readInt32(z) & (-45)) | 16;
                this.flags = readInt32;
                this.only_new_subscribers = TLObject.hasFlag(readInt32, 1);
                this.channels = Vector.deserializeLong(inputSerializedData, z);
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.countries_iso2 = Vector.deserializeString(inputSerializedData, z);
                }
                this.quantity = inputSerializedData.readInt32(z);
                this.months = inputSerializedData.readInt32(z);
                this.until_date = inputSerializedData.readInt32(z);
                return;
            default:
                int readInt322 = (inputSerializedData.readInt32(z) & (-33)) | 16;
                this.flags = readInt322;
                this.only_new_subscribers = TLObject.hasFlag(readInt322, 1);
                this.winners_are_visible = TLObject.hasFlag(this.flags, 4);
                this.channels = Vector.deserializeLong(inputSerializedData, z);
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.countries_iso2 = Vector.deserializeString(inputSerializedData, z);
                }
                if (TLObject.hasFlag(this.flags, 8)) {
                    this.prize_description = inputSerializedData.readString(z);
                }
                this.quantity = inputSerializedData.readInt32(z);
                this.months = inputSerializedData.readInt32(z);
                this.until_date = inputSerializedData.readInt32(z);
                return;
        }
    }
}
