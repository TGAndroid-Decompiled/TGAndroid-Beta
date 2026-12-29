package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class g2c extends e2c {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readInt64(z);
        this.access_hash = inputSerializedData.readInt64(z);
        this.size = inputSerializedData.readInt32(z);
        this.dc_id = inputSerializedData.readInt32(z);
        this.key_fingerprint = inputSerializedData.readInt32(z);
    }
}
