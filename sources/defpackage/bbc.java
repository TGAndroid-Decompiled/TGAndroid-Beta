package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
public class bbc extends uac {
    public TL_stories.TL_geoPointAddress address;
    public int flags;
    public t0c geo;

    @Override
    public final String getName() {
        return "mediaAreaGeoPoint";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.coordinates = vac.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.geo = t0c.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.address = TL_stories.TL_geoPointAddress.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-891992787);
        outputSerializedData.writeInt32(this.flags);
        this.coordinates.serializeToStream(outputSerializedData);
        this.geo.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.address.serializeToStream(outputSerializedData);
        }
    }
}
