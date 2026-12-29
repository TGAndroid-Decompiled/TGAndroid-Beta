package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class pec extends oec {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.user_id = inputSerializedData.readInt32(z);
    }
}
