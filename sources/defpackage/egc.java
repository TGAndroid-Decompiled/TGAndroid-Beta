package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class egc extends mfc {
    @Override
    public final String getName() {
        return "messageMediaPaidMedia";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.stars_amount = inputSerializedData.readInt64(z);
        this.extended_media = Vector.deserialize(inputSerializedData, new nkb((byte) 27), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1467669359);
        outputSerializedData.writeInt64(this.stars_amount);
        Vector.serialize(outputSerializedData, this.extended_media);
    }
}
