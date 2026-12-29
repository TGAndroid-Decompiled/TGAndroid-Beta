package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class tec extends sec {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.inviter_id = inputSerializedData.readInt32(z);
    }
}
