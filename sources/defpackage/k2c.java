package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class k2c extends g2c {
    public qpc option;
    public h7c purpose;

    @Override
    public final String getName() {
        return "inputInvoicePremiumGiftCode";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        this.purpose = h7c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        int readInt32 = inputSerializedData.readInt32(z);
        if (629052971 != readInt32) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        this.option = (qpc) TLObject.TLdeserialize("premiumGiftCodeOption", tLObject, inputSerializedData, readInt32, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1734841331);
        this.purpose.serializeToStream(outputSerializedData);
        this.option.serializeToStream(outputSerializedData);
    }
}
