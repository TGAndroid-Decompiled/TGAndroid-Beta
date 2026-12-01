package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class jh1 implements Runnable {
    public final byte a = 1;
    public final TLObject b;
    public final TLRPC.TL_error c;
    public final shc d;

    public jh1(i2b i2bVar, TLObject tLObject, TLRPC.TL_error tL_error, shc shcVar) {
        this.b = tLObject;
        this.c = tL_error;
        this.d = shcVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        shc shcVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        TLObject tLObject = this.b;
        switch (b) {
            case 0:
                if (tLObject != null) {
                    shcVar.a((TL_stories.TL_premium_boostsStatus) tLObject);
                    return;
                }
                e Q = LaunchActivity.Q();
                if (tL_error != null && Q != null && "CHANNEL_PRIVATE".equals(tL_error.text)) {
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity == null || !launchActivity.isFinishing()) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, Q.getResourceProvider(), Q.getContext());
                        String M0 = ve6.M0(2131689472, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M0;
                        HashMap hashMap = new HashMap();
                        int i = ctb.L5;
                        hashMap.put("info1", Integer.valueOf(ctb.w0(null, i, false)));
                        hashMap.put("info2", Integer.valueOf(ctb.w0(null, i, false)));
                        alertDialog$Builder.l(2131624110, 52, ctb.w0(null, i, false), hashMap);
                        hdVar.X = true;
                        hdVar.S = ve6.M0(2131752291, null);
                        hdVar.U = ve6.M0(2131752407, null);
                        m00.u(null, 2131751998, alertDialog$Builder, null);
                    }
                } else {
                    p31.Y().g0(tL_error, false);
                }
                shcVar.a(null);
                return;
            default:
                if (!(tLObject instanceof TLRPC.TL_payments_paymentFormStarGift)) {
                    if (tL_error == null) {
                        str = "NO_PAYMENT_FORM";
                    } else {
                        str = tL_error.text;
                    }
                    i2b.c(str);
                    shcVar.a(null);
                    return;
                }
                shcVar.a((TLRPC.TL_payments_paymentFormStarGift) tLObject);
                return;
        }
    }

    public jh1(TLObject tLObject, shc shcVar, TLRPC.TL_error tL_error) {
        this.b = tLObject;
        this.d = shcVar;
        this.c = tL_error;
    }
}
