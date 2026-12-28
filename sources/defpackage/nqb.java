package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class nqb extends mqb {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.command = inputSerializedData.readString(z);
        this.description = inputSerializedData.readString(z);
    }
}
