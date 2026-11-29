package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class vh1 implements Runnable {
    public final byte a = 1;
    public final TLObject b;
    public final TLRPC.TL_error c;
    public final rfc d;

    public vh1(e0b e0bVar, TLObject tLObject, TLRPC.TL_error tL_error, rfc rfcVar) {
        this.b = tLObject;
        this.c = tL_error;
        this.d = rfcVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        rfc rfcVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        TLObject tLObject = this.b;
        switch (b) {
            case 0:
                if (tLObject != null) {
                    rfcVar.a((TL_stories.TL_premium_boostsStatus) tLObject);
                    return;
                }
                e Q = LaunchActivity.Q();
                if (tL_error != null && Q != null && "CHANNEL_PRIVATE".equals(tL_error.text)) {
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity == null || !launchActivity.isFinishing()) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, Q.getResourceProvider(), Q.getContext());
                        String M0 = nd6.M0(2131689472, null);
                        ie ieVar = alertDialog$Builder.a;
                        ieVar.S = M0;
                        HashMap hashMap = new HashMap();
                        int i = brb.L5;
                        hashMap.put("info1", Integer.valueOf(brb.w0(null, i, false)));
                        hashMap.put("info2", Integer.valueOf(brb.w0(null, i, false)));
                        alertDialog$Builder.l(2131624108, 52, brb.w0(null, i, false), hashMap);
                        ieVar.X = true;
                        ieVar.S = nd6.M0(2131752267, null);
                        ieVar.U = nd6.M0(2131752383, null);
                        b10.u(null, 2131751974, alertDialog$Builder, null);
                    }
                } else {
                    d41.Y().g0(tL_error, false);
                }
                rfcVar.a(null);
                return;
            default:
                if (!(tLObject instanceof TLRPC.TL_payments_paymentFormStarGift)) {
                    if (tL_error == null) {
                        str = "NO_PAYMENT_FORM";
                    } else {
                        str = tL_error.text;
                    }
                    e0b.c(str);
                    rfcVar.a(null);
                    return;
                }
                rfcVar.a((TLRPC.TL_payments_paymentFormStarGift) tLObject);
                return;
        }
    }

    public vh1(TLObject tLObject, rfc rfcVar, TLRPC.TL_error tL_error) {
        this.b = tLObject;
        this.d = rfcVar;
        this.c = tL_error;
    }
}
