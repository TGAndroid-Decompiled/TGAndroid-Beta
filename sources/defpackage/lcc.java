package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class lcc extends gac {
    public int count;
    public long stars;

    @Override
    public final String getName() {
        return "messageActionPaidMessagesRefunded";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.count = inputSerializedData.readInt32(z);
        this.stars = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1407246387);
        outputSerializedData.writeInt32(this.count);
        outputSerializedData.writeInt64(this.stars);
    }
}
