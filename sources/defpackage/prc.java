package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class prc extends nrc {
    public long stars_amount;

    @Override
    public final String getName() {
        return "requirementToContactPaidMessages";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.stars_amount = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1258914157);
        outputSerializedData.writeInt64(this.stars_amount);
    }
}
