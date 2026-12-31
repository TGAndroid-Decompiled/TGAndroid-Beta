package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class kac extends jac {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags |= 1;
        this.domain = inputSerializedData.readString(z);
    }
}
