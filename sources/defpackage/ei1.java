package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ei1 implements Runnable {
    public final byte a = 1;
    public final TLObject b;
    public final TLRPC.TL_error c;
    public final xkc d;

    public ei1(o5b o5bVar, TLObject tLObject, TLRPC.TL_error tL_error, xkc xkcVar) {
        this.b = tLObject;
        this.c = tL_error;
        this.d = xkcVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        xkc xkcVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        TLObject tLObject = this.b;
        switch (b) {
            case 0:
                if (tLObject != null) {
                    xkcVar.a((TL_stories.TL_premium_boostsStatus) tLObject);
                    return;
                }
                e Q = LaunchActivity.Q();
                if (tL_error != null && Q != null && "CHANNEL_PRIVATE".equals(tL_error.text)) {
                    LaunchActivity launchActivity = LaunchActivity.I1;
                    if (launchActivity == null || !launchActivity.isFinishing()) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, Q.getResourceProvider(), Q.getContext());
                        String M0 = jh6.M0(2131689472, null);
                        ce ceVar = alertDialog$Builder.a;
                        ceVar.S = M0;
                        HashMap hashMap = new HashMap();
                        int i = jwb.L5;
                        hashMap.put("info1", Integer.valueOf(jwb.x0(null, i, false)));
                        hashMap.put("info2", Integer.valueOf(jwb.x0(null, i, false)));
                        alertDialog$Builder.l(2131624111, 52, jwb.x0(null, i, false), hashMap);
                        ceVar.X = true;
                        ceVar.S = jh6.M0(2131752293, null);
                        ceVar.U = jh6.M0(2131752409, null);
                        j10.u(null, 2131752000, alertDialog$Builder, null);
                    }
                } else {
                    m41.Y().g0(tL_error, false);
                }
                xkcVar.a(null);
                return;
            default:
                if (!(tLObject instanceof TLRPC.TL_payments_paymentFormStarGift)) {
                    if (tL_error == null) {
                        str = "NO_PAYMENT_FORM";
                    } else {
                        str = tL_error.text;
                    }
                    o5b.c(str);
                    xkcVar.a(null);
                    return;
                }
                xkcVar.a((TLRPC.TL_payments_paymentFormStarGift) tLObject);
                return;
        }
    }

    public ei1(TLObject tLObject, xkc xkcVar, TLRPC.TL_error tL_error) {
        this.b = tLObject;
        this.d = xkcVar;
        this.c = tL_error;
    }
}
