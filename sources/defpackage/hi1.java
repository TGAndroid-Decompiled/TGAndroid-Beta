package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class hi1 implements Runnable {
    public final byte a = 1;
    public final TLObject b;
    public final TLRPC.TL_error c;
    public final qmc d;

    public hi1(a7b a7bVar, TLObject tLObject, TLRPC.TL_error tL_error, qmc qmcVar) {
        this.b = tLObject;
        this.c = tL_error;
        this.d = qmcVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        qmc qmcVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        TLObject tLObject = this.b;
        switch (b) {
            case 0:
                if (tLObject != null) {
                    qmcVar.a((TL_stories.TL_premium_boostsStatus) tLObject);
                    return;
                }
                e Q = LaunchActivity.Q();
                if (tL_error != null && Q != null && "CHANNEL_PRIVATE".equals(tL_error.text)) {
                    LaunchActivity launchActivity = LaunchActivity.I1;
                    if (launchActivity == null || !launchActivity.isFinishing()) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, Q.getResourceProvider(), Q.getContext());
                        String M0 = fi6.M0(2131689472, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        HashMap hashMap = new HashMap();
                        int i = vxb.F5;
                        hashMap.put("info1", Integer.valueOf(vxb.v0(null, i, false)));
                        hashMap.put("info2", Integer.valueOf(vxb.v0(null, i, false)));
                        alertDialog$Builder.l(2131624111, 52, vxb.v0(null, i, false), hashMap);
                        deVar.X = true;
                        deVar.S = fi6.M0(2131752293, null);
                        deVar.U = fi6.M0(2131752409, null);
                        o40.v(null, 2131752000, alertDialog$Builder, null);
                    }
                } else {
                    m41.Y().g0(tL_error, false);
                }
                qmcVar.a(null);
                return;
            default:
                if (!(tLObject instanceof TLRPC.TL_payments_paymentFormStarGift)) {
                    if (tL_error == null) {
                        str = "NO_PAYMENT_FORM";
                    } else {
                        str = tL_error.text;
                    }
                    a7b.c(str);
                    qmcVar.a(null);
                    return;
                }
                qmcVar.a((TLRPC.TL_payments_paymentFormStarGift) tLObject);
                return;
        }
    }

    public hi1(TLObject tLObject, qmc qmcVar, TLRPC.TL_error tL_error) {
        this.b = tLObject;
        this.d = qmcVar;
        this.c = tL_error;
    }
}
