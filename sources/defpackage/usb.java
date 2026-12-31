package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public final class usb extends tsb {
    public final byte a;

    public usb(byte b) {
        this.a = b;
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.flags = inputSerializedData.readInt32(z);
                this.chat_id = inputSerializedData.readInt32(z);
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.self_participant = ksb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                    return;
                }
                return;
            default:
                this.chat_id = inputSerializedData.readInt32(z);
                return;
        }
    }
}
