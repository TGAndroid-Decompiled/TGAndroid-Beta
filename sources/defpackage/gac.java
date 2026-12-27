package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class gac extends x9c {
    public String payload;
    public int qts;
    public long user_id;

    @Override
    public final String getName() {
        return "updateBotPurchasedPaidMedia";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.user_id = inputSerializedData.readInt64(z);
        this.payload = inputSerializedData.readString(z);
        this.qts = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(675009298);
        outputSerializedData.writeInt64(this.user_id);
        outputSerializedData.writeString(this.payload);
        outputSerializedData.writeInt32(this.qts);
    }
}
