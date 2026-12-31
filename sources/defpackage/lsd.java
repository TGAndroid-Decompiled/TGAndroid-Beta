package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class lsd extends ksd {
    @Override
    public final String getName() {
        return "photos.photos";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.photos = Vector.deserialize(inputSerializedData, new une((byte) 15), z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1916114267);
        Vector.serialize(outputSerializedData, this.photos);
        Vector.serialize(outputSerializedData, this.users);
    }
}
