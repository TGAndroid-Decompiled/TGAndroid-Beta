package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class ihe extends TLMethod {
    public String number;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (1042605427 != i) {
            tLObject = null;
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.open_urls = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (xpd) TLObject.TLdeserialize("payments.bankCardData", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "payments.getBankCardData";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(779736953);
        outputSerializedData.writeString(this.number);
    }
}
