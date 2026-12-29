package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public class l3c extends k3c {
    public static final int constructor = -1297942941;
    public int flags;

    @Override
    public String getName() {
        return "geoPoint";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this._long = inputSerializedData.readDouble(z);
        this.lat = inputSerializedData.readDouble(z);
        this.access_hash = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.accuracy_radius = inputSerializedData.readInt32(z);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1297942941);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeDouble(this._long);
        outputSerializedData.writeDouble(this.lat);
        outputSerializedData.writeInt64(this.access_hash);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.accuracy_radius);
        }
    }
}
