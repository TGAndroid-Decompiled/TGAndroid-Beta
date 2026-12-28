package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class jub extends iub {
    public String address;
    public t0c geo_point;

    @Override
    public final String getName() {
        return "channelLocation";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.geo_point = t0c.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.address = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(547062491);
        this.geo_point.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.address);
    }
}
