package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
public final class b2c extends a2c {
    public String address;
    public TLRPC.GeoPoint geo_point;

    @Override
    public final String getName() {
        return "channelLocation";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.geo_point = TLRPC.GeoPoint.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.address = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(547062491);
        this.geo_point.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.address);
    }
}
