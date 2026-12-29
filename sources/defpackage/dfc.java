package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class dfc extends aec {
    public int distance;
    public ukc from_id;
    public ukc to_id;

    @Override
    public final String getName() {
        return "messageActionGeoProximityReached";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.from_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.to_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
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
