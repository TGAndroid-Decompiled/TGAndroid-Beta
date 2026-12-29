package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class skc extends TLObject {
    public String email;
    public int flags;
    public String name;
    public String phone;
    public qmc shipping_address;

    public static skc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-1868808300 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (skc) TLObject.TLdeserialize("paymentRequestedInfo", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "paymentRequestedInfo";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.name = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.phone = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.email = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            int readInt322 = inputSerializedData.readInt32(z);
            if (512535275 != readInt322) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
            this.shipping_address = (qmc) TLObject.TLdeserialize("postAddress", tLObject, inputSerializedData, readInt322, z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1868808300);
        outputSerializedData.writeInt32(this.flags);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.name);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.phone);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.email);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.shipping_address.serializeToStream(outputSerializedData);
        }
    }
}
