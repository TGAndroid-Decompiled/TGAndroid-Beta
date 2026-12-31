package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class pmc extends TLObject {
    public h4c peer;

    public static pmc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -596837136) {
            if (i != 520887001) {
                if (i != 543872158) {
                    tLObject = null;
                } else {
                    tLObject = new TLObject();
                }
            } else {
                tLObject = new TLObject();
            }
        } else {
            tLObject = new TLObject();
        }
        return (pmc) TLObject.TLdeserialize("PaidReactionPrivacy", tLObject, inputSerializedData, i, z);
    }
}
