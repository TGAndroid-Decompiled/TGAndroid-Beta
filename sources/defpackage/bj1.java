package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class bj1 implements Runnable {
    public final byte a = 1;
    public final TLObject b;
    public final TLRPC.TL_error c;
    public final yvc d;

    public bj1(afb afbVar, TLObject tLObject, TLRPC.TL_error tL_error, yvc yvcVar) {
        this.b = tLObject;
        this.c = tL_error;
        this.d = yvcVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        yvc yvcVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        TLObject tLObject = this.b;
        switch (b) {
            case 0:
                if (tLObject != null) {
                    yvcVar.a((TL_stories.TL_premium_boostsStatus) tLObject);
                    return;
                }
                e Q = LaunchActivity.Q();
                if (tL_error != null && Q != null && "CHANNEL_PRIVATE".equals(tL_error.text)) {
                    LaunchActivity launchActivity = LaunchActivity.L1;
                    if (launchActivity == null || !launchActivity.isFinishing()) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, Q.getResourceProvider(), Q.getContext());
                        String M0 = on6.M0(2131689472, null);
                        ee eeVar = alertDialog$Builder.a;
                        eeVar.V = M0;
                        HashMap hashMap = new HashMap();
                        int i = j6c.F5;
                        hashMap.put("info1", Integer.valueOf(j6c.v0(null, i, false)));
                        hashMap.put("info2", Integer.valueOf(j6c.v0(null, i, false)));
                        alertDialog$Builder.l(2131624127, 52, j6c.v0(null, i, false), hashMap);
                        eeVar.a0 = true;
                        eeVar.V = on6.M0(2131752293, null);
                        eeVar.X = on6.M0(2131752409, null);
                        y40.v(null, 2131752000, alertDialog$Builder, null);
                    }
                } else {
                    d51.Y().g0(tL_error, false);
                }
                yvcVar.a(null);
                return;
            default:
                if (!(tLObject instanceof TLRPC.TL_payments_paymentFormStarGift)) {
                    if (tL_error == null) {
                        str = "NO_PAYMENT_FORM";
                    } else {
                        str = tL_error.text;
                    }
                    afb.c(str);
                    yvcVar.a(null);
                    return;
                }
                yvcVar.a((TLRPC.TL_payments_paymentFormStarGift) tLObject);
                return;
        }
    }

    public bj1(TLObject tLObject, yvc yvcVar, TLRPC.TL_error tL_error) {
        this.b = tLObject;
        this.d = yvcVar;
        this.c = tL_error;
    }
}
