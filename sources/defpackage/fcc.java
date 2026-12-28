package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class fcc extends ecc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.channel_id = inputSerializedData.readInt32(z);
    }
}
