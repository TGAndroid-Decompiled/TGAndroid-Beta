package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class pyb extends nyb {
    public final byte a;

    public pyb(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.access_hash = 0L;
                return;
            default:
                return;
        }
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this._long = inputSerializedData.readDouble(z);
                this.lat = inputSerializedData.readDouble(z);
                this.access_hash = inputSerializedData.readInt64(z);
                return;
            default:
                this._long = inputSerializedData.readDouble(z);
                this.lat = inputSerializedData.readDouble(z);
                return;
        }
    }
}
