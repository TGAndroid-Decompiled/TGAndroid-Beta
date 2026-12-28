package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class j9d extends TLObject {
    public static j9d TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_help_promoData_layer202;
        if (i != -1942390465) {
            if (i != -1728664459) {
                if (i != 145021050) {
                    tL_help_promoData_layer202 = null;
                } else {
                    tL_help_promoData_layer202 = new k9d();
                }
            } else {
                tL_help_promoData_layer202 = new TLObject();
            }
        } else {
            tL_help_promoData_layer202 = new TLRPC.TL_help_promoData_layer202();
        }
        return (j9d) TLObject.TLdeserialize("help.PromoData", tL_help_promoData_layer202, inputSerializedData, i, z);
    }
}
