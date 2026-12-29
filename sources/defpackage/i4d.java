package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class i4d extends f4d {
    public int x;
    public int y;

    @Override
    public final String getName() {
        return "videoMessageTrackEventDataPipMove";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.x = inputSerializedData.readInt32(z);
        this.y = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-789430660);
        outputSerializedData.writeInt32(this.x);
        outputSerializedData.writeInt32(this.y);
    }
}
