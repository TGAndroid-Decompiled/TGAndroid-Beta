package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public final class dnb extends cnb {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.can_modify_custom_description = TLObject.hasFlag(readInt32, 2);
        this.icon = inputSerializedData.readInt64(z);
        this.company = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.custom_description = toe.a(inputSerializedData.readString(z));
        }
    }
}
