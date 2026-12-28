package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class u5c extends r5c {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.channel_id = inputSerializedData.readInt32(z);
        this.access_hash = inputSerializedData.readInt64(z);
    }
}
