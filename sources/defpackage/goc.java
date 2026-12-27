package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class goc extends TLObject {
    public static goc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -666824391) {
            if (i != 1314881805) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            tLObject = new TLObject();
        }
        return (goc) TLObject.TLdeserialize("payments.PaymentResult", tLObject, inputSerializedData, i, z);
    }
}
