package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class ixb extends hxb {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readInt32(z);
        this.title = inputSerializedData.readString(z);
    }
}
