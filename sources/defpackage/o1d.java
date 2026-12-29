package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class o1d extends rvc {
    public h3d status;
    public long user_id;

    @Override
    public final String getName() {
        return "updateUserStatus";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.user_id = inputSerializedData.readInt64(z);
        this.status = h3d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-440534818);
        outputSerializedData.writeInt64(this.user_id);
        this.status.serializeToStream(outputSerializedData);
    }
}
