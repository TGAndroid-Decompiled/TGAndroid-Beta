package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class mrd extends TLObject {
    public String url;

    @Override
    public final String getName() {
        return "payments.starGiftWithdrawalUrl";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.url = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2069218660);
        outputSerializedData.writeString(this.url);
    }
}
