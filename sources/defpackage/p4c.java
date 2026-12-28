package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class p4c extends l4c {
    public ckc option;
    public m8c purpose;

    @Override
    public final String getName() {
        return "inputInvoicePremiumGiftCode";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        this.purpose = m8c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        int readInt32 = inputSerializedData.readInt32(z);
        if (629052971 != readInt32) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        this.option = (ckc) TLObject.TLdeserialize("premiumGiftCodeOption", tLObject, inputSerializedData, readInt32, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1734841331);
        this.purpose.serializeToStream(outputSerializedData);
        this.option.serializeToStream(outputSerializedData);
    }
}
