package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class v7d extends a2d {
    public String phone;
    public long user_id;

    @Override
    public final String getName() {
        return "updateUserPhone";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.user_id = inputSerializedData.readInt64(z);
        this.phone = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(88680979);
        outputSerializedData.writeInt64(this.user_id);
        outputSerializedData.writeString(this.phone);
    }
}
