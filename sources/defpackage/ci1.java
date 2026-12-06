package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ci1 implements Runnable {
    public final byte a = 0;
    public final TLObject b;
    public final TLRPC.TL_error c;
    public final mkc d;

    public ci1(x4b x4bVar, TLObject tLObject, TLRPC.TL_error tL_error, mkc mkcVar) {
        this.b = tLObject;
        this.c = tL_error;
        this.d = mkcVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        mkc mkcVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        TLObject tLObject = this.b;
        switch (b) {
            case 0:
                if (tLObject != null) {
                    mkcVar.a((TL_stories.TL_premium_boostsStatus) tLObject);
                    return;
                }
                e Q = LaunchActivity.Q();
                if (tL_error != null && Q != null && "CHANNEL_PRIVATE".equals(tL_error.text)) {
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity == null || !launchActivity.isFinishing()) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, Q.getResourceProvider(), Q.getContext());
                        String M0 = fg6.M0(2131689472, null);
                        wd wdVar = alertDialog$Builder.a;
                        wdVar.S = M0;
                        HashMap hashMap = new HashMap();
                        int i = svb.L5;
                        hashMap.put("info1", Integer.valueOf(svb.x0(null, i, false)));
                        hashMap.put("info2", Integer.valueOf(svb.x0(null, i, false)));
                        alertDialog$Builder.l(2131624111, 52, svb.x0(null, i, false), hashMap);
                        wdVar.X = true;
                        wdVar.S = fg6.M0(2131752292, null);
                        wdVar.U = fg6.M0(2131752408, null);
                        f10.u(null, 2131751999, alertDialog$Builder, null);
                    }
                } else {
                    h41.Y().g0(tL_error, false);
                }
                mkcVar.a(null);
                return;
            default:
                if (!(tLObject instanceof TLRPC.TL_payments_paymentFormStarGift)) {
                    if (tL_error == null) {
                        str = "NO_PAYMENT_FORM";
                    } else {
                        str = tL_error.text;
                    }
                    x4b.c(str);
                    mkcVar.a(null);
                    return;
                }
                mkcVar.a((TLRPC.TL_payments_paymentFormStarGift) tLObject);
                return;
        }
    }

    public ci1(TLObject tLObject, mkc mkcVar, TLRPC.TL_error tL_error) {
        this.b = tLObject;
        this.d = mkcVar;
        this.c = tL_error;
    }
}
