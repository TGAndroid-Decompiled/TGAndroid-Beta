package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class gdd extends fdd {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readInt64(z);
    }
}
