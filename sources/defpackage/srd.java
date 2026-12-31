package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class srd extends TLObject {
    public String url;

    @Override
    public final String getName() {
        return "payments.starsRevenueWithdrawalUrl";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.url = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(497778871);
        outputSerializedData.writeString(this.url);
    }
}
