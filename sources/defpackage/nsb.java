package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class nsb extends msb {
    public final byte a;

    public nsb(byte b) {
        this.a = b;
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.user_id = inputSerializedData.readInt32(z);
                this.inviter_id = inputSerializedData.readInt32(z);
                this.date = inputSerializedData.readInt32(z);
                return;
            default:
                this.user_id = inputSerializedData.readInt64(z);
                this.inviter_id = inputSerializedData.readInt64(z);
                this.date = inputSerializedData.readInt32(z);
                return;
        }
    }
}
