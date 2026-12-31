package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class tnc extends snc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.channel_id = inputSerializedData.readInt32(z);
    }
}
