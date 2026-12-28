package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class c6c extends z5c {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.user_id = inputSerializedData.readInt32(z);
        this.access_hash = inputSerializedData.readInt64(z);
    }
}
