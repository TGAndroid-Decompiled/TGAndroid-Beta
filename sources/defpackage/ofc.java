package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class ofc extends nfc {
    public final byte a;

    public ofc(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.vcard = "";
                return;
            default:
                return;
        }
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.phone_number = inputSerializedData.readString(z);
                this.first_name = inputSerializedData.readString(z);
                this.last_name = inputSerializedData.readString(z);
                this.vcard = inputSerializedData.readString(z);
                this.user_id = inputSerializedData.readInt32(z);
                return;
            default:
                this.phone_number = inputSerializedData.readString(z);
                this.first_name = inputSerializedData.readString(z);
                this.last_name = inputSerializedData.readString(z);
                this.user_id = inputSerializedData.readInt32(z);
                return;
        }
    }
}
