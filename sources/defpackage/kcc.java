package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class kcc extends jcc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.stars = inputSerializedData.readInt64(z);
    }
}
