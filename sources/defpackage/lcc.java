package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class lcc extends ibc {
    public int distance;
    public cic from_id;
    public cic to_id;

    @Override
    public final String getName() {
        return "messageActionGeoProximityReached";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.from_id = cic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.to_id = cic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.distance = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1730095465);
        this.from_id.serializeToStream(outputSerializedData);
        this.to_id.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.distance);
    }
}
