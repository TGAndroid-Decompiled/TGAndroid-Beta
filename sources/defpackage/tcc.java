package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class tcc extends scc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.winners_count = inputSerializedData.readInt32(z);
        this.unclaimed_count = inputSerializedData.readInt32(z);
    }
}
