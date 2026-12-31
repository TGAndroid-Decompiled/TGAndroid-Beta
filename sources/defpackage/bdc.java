package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class bdc extends adc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.theme = jbi.a(inputSerializedData.readString(z));
    }
}
