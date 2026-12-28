package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class bcc extends acc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.inviter_id = inputSerializedData.readInt32(z);
    }
}
