package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class b15 implements w7f {
    public final byte a;
    public final d8f b;

    public b15(d8f d8fVar, byte b) {
        this.a = b;
        this.b = d8fVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        d8f d8fVar = this.b;
        switch (b) {
            case 0:
                TL_stars.starGiftUpgradeAttributes stargiftupgradeattributes = (TL_stars.starGiftUpgradeAttributes) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (stargiftupgradeattributes != null) {
                    d8fVar.a(stargiftupgradeattributes.attributes);
                    return;
                } else {
                    d8fVar.a(null);
                    return;
                }
            default:
                bcd bcdVar = (bcd) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (bcdVar instanceof ccd) {
                    d8fVar.a(((ccd) bcdVar).sets);
                    return;
                } else {
                    d8fVar.a(new ArrayList());
                    return;
                }
        }
    }
}
