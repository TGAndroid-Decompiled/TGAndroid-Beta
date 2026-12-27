package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class c55 implements jhe {
    public final byte a;
    public final qhe b;

    public c55(qhe qheVar, byte b) {
        this.a = b;
        this.b = qheVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        qhe qheVar = this.b;
        switch (b) {
            case 0:
                TL_stars.starGiftUpgradeAttributes stargiftupgradeattributes = (TL_stars.starGiftUpgradeAttributes) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (stargiftupgradeattributes != null) {
                    qheVar.a(stargiftupgradeattributes.attributes);
                    return;
                } else {
                    qheVar.a(null);
                    return;
                }
            default:
                bmc bmcVar = (bmc) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (bmcVar instanceof cmc) {
                    qheVar.a(((cmc) bmcVar).sets);
                    return;
                } else {
                    qheVar.a(new ArrayList());
                    return;
                }
        }
    }
}
