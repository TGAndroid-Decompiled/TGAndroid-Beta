package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class lfc extends kfc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.winners_count = inputSerializedData.readInt32(z);
        this.unclaimed_count = inputSerializedData.readInt32(z);
    }
}
