package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class s6d extends p6d {
    public int until_date;

    @Override
    public final String getName() {
        return "account.resetPasswordRequestedWait";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.until_date = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-370148227);
        outputSerializedData.writeInt32(this.until_date);
    }
}
