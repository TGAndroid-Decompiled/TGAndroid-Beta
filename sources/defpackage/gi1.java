package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class gi1 implements Runnable {
    public final byte a = 0;
    public final TLObject b;
    public final TLRPC.TL_error c;
    public final glc d;

    public gi1(s5b s5bVar, TLObject tLObject, TLRPC.TL_error tL_error, glc glcVar) {
        this.b = tLObject;
        this.c = tL_error;
        this.d = glcVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        glc glcVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        TLObject tLObject = this.b;
        switch (b) {
            case 0:
                if (tLObject != null) {
                    glcVar.a((TL_stories.TL_premium_boostsStatus) tLObject);
                    return;
                }
                e Q = LaunchActivity.Q();
                if (tL_error != null && Q != null && "CHANNEL_PRIVATE".equals(tL_error.text)) {
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity == null || !launchActivity.isFinishing()) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, Q.getResourceProvider(), Q.getContext());
                        String M0 = kh6.M0(2131689472, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        HashMap hashMap = new HashMap();
                        int i = nwb.L5;
                        hashMap.put("info1", Integer.valueOf(nwb.x0(null, i, false)));
                        hashMap.put("info2", Integer.valueOf(nwb.x0(null, i, false)));
                        alertDialog$Builder.l(2131624111, 52, nwb.x0(null, i, false), hashMap);
                        deVar.X = true;
                        deVar.S = kh6.M0(2131752292, null);
                        deVar.U = kh6.M0(2131752408, null);
                        k10.u(null, 2131751999, alertDialog$Builder, null);
                    }
                } else {
                    m41.Y().g0(tL_error, false);
                }
                glcVar.a(null);
                return;
            default:
                if (!(tLObject instanceof TLRPC.TL_payments_paymentFormStarGift)) {
                    if (tL_error == null) {
                        str = "NO_PAYMENT_FORM";
                    } else {
                        str = tL_error.text;
                    }
                    s5b.c(str);
                    glcVar.a(null);
                    return;
                }
                glcVar.a((TLRPC.TL_payments_paymentFormStarGift) tLObject);
                return;
        }
    }

    public gi1(TLObject tLObject, glc glcVar, TLRPC.TL_error tL_error) {
        this.b = tLObject;
        this.d = glcVar;
        this.c = tL_error;
    }
}
