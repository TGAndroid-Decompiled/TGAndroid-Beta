package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class onb extends TLObject {
    public String address;
    public int flags;
    public lyb geo_point;

    public static onb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-1403249929 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (onb) TLObject.TLdeserialize("businessLocation", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "businessLocation";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.geo_point = lyb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.address = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1403249929);
        outputSerializedData.writeInt32(this.flags);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.geo_point.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeString(this.address);
    }
}
