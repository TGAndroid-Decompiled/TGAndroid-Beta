package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class jcc extends icc {
    public long access_hash;
    public w6c geo_point;
    public int h;
    public int scale;
    public int w;
    public int zoom;

    @Override
    public final String getName() {
        return "inputWebFileGeoPointLocation";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.geo_point = w6c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.access_hash = inputSerializedData.readInt64(z);
        this.w = inputSerializedData.readInt32(z);
        this.h = inputSerializedData.readInt32(z);
        this.zoom = inputSerializedData.readInt32(z);
        this.scale = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1625153079);
        this.geo_point.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.access_hash);
        outputSerializedData.writeInt32(this.w);
        outputSerializedData.writeInt32(this.h);
        outputSerializedData.writeInt32(this.zoom);
        outputSerializedData.writeInt32(this.scale);
    }
}
