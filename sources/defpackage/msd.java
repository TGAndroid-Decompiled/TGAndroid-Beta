package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class msd extends ksd {
    @Override
    public final String getName() {
        return "photos.photosSlice";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.count = inputSerializedData.readInt32(z);
        this.photos = Vector.deserialize(inputSerializedData, new une((byte) 15), z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(352657236);
        outputSerializedData.writeInt32(this.count);
        Vector.serialize(outputSerializedData, this.photos);
        Vector.serialize(outputSerializedData, this.users);
    }
}
