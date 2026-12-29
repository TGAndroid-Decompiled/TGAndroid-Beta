package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class phd extends TLObject {
    public static phd TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -512366993) {
            if (i != 13456752) {
                if (i != 1130879648) {
                    tLObject = null;
                } else {
                    tLObject = new TLObject();
                }
            } else {
                tLObject = new TLRPC.TL_payments_giveawayInfoResults_layer186();
            }
        } else {
            tLObject = new TLObject();
        }
        return (phd) TLObject.TLdeserialize("payments.GiveawayInfo", tLObject, inputSerializedData, i, z);
    }
}
