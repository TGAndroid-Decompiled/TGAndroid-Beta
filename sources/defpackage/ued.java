package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class ued extends TLObject {
    public ArrayList<uxb> rates;

    @Override
    public final String getName() {
        return "payments.currencyRates";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.rates = Vector.deserialize(inputSerializedData, new ncd((byte) 11), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1144199998);
        Vector.serialize(outputSerializedData, this.rates);
    }
}
