package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class psb extends osb {
    public final byte a;

    public psb(byte b) {
        this.a = b;
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.user_id = inputSerializedData.readInt32(z);
                return;
            default:
                this.user_id = inputSerializedData.readInt64(z);
                return;
        }
    }
}
