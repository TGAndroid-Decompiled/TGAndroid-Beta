package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_wallet;
public final class coc extends TLObject {
    public ArrayList<TL_wallet.currencyRate> rates;

    @Override
    public final String getName() {
        return "payments.currencyRates";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.rates = Vector.deserialize(inputSerializedData, new fjc((byte) 21), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1144199998);
        Vector.serialize(outputSerializedData, this.rates);
    }
}
