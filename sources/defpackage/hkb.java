package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class hkb extends TLObject {
    public int days;

    @Override
    public final String getName() {
        return "accountDaysTTL";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.days = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1194283041);
        outputSerializedData.writeInt32(this.days);
    }
}
