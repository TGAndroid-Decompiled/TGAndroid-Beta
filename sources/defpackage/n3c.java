package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class n3c extends l3c {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this._long = inputSerializedData.readDouble(z);
        this.lat = inputSerializedData.readDouble(z);
        this.access_hash = inputSerializedData.readInt64(z);
    }
}
