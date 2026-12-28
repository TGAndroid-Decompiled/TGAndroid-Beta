package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class g4c extends f4c {
    public final byte a;

    public g4c(byte b) {
        this.a = b;
    }

    @Override
    public final String getName() {
        switch (this.a) {
            case 0:
                return "inputGeoPoint";
            default:
                return "inputGeoPointEmpty";
        }
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.flags = inputSerializedData.readInt32(z);
                this.lat = inputSerializedData.readDouble(z);
                this._long = inputSerializedData.readDouble(z);
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.accuracy_radius = inputSerializedData.readInt32(z);
                    return;
                }
                return;
            default:
                super.readParams(inputSerializedData, z);
                return;
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(1210199983);
                outputSerializedData.writeInt32(this.flags);
                outputSerializedData.writeDouble(this.lat);
                outputSerializedData.writeDouble(this._long);
                if (TLObject.hasFlag(this.flags, 1)) {
                    outputSerializedData.writeInt32(this.accuracy_radius);
                    return;
                }
                return;
            default:
                outputSerializedData.writeInt32(-457104426);
                return;
        }
    }
}
