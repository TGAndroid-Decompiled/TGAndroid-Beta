package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class v8c extends u8c {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.stars = inputSerializedData.readInt64(z);
        this.currency = inputSerializedData.readString(z);
        this.amount = inputSerializedData.readInt64(z);
    }
}
