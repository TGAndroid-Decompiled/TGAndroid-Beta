package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class k3d extends j3d {
    @Override
    public final String getName() {
        return "account.emojiStatuses";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt64(z);
        this.statuses = Vector.deserialize(inputSerializedData, new vsc((byte) 15), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1866176559);
        outputSerializedData.writeInt64(this.hash);
        Vector.serialize(outputSerializedData, this.statuses);
    }
}
