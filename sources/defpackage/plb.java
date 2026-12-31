package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class plb extends olb {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.command = inputSerializedData.readString(z);
        this.description = inputSerializedData.readString(z);
    }
}
