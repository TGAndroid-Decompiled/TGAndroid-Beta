package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class c8c extends x7c {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.user_id = inputSerializedData.readInt32(z);
        this.access_hash = inputSerializedData.readInt64(z);
    }
}
