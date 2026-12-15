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
    public final zmc d;

    public hi1(e7b e7bVar, TLObject tLObject, TLRPC.TL_error tL_error, zmc zmcVar) {
        this.b = tLObject;
        this.c = tL_error;
        this.d = zmcVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        zmc zmcVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        TLObject tLObject = this.b;
        switch (b) {
            case 0:
                if (tLObject != null) {
                    zmcVar.a((TL_stories.TL_premium_boostsStatus) tLObject);
                    return;
                }
                e Q = LaunchActivity.Q();
                if (tL_error != null && Q != null && "CHANNEL_PRIVATE".equals(tL_error.text)) {
                    LaunchActivity launchActivity = LaunchActivity.I1;
                    if (launchActivity == null || !launchActivity.isFinishing()) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, Q.getResourceProvider(), Q.getContext());
                        String M0 = ii6.M0(2131689472, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        HashMap hashMap = new HashMap();
                        int i = eyb.F5;
                        hashMap.put("info1", Integer.valueOf(eyb.v0(null, i, false)));
                        hashMap.put("info2", Integer.valueOf(eyb.v0(null, i, false)));
                        alertDialog$Builder.l(2131624111, 52, eyb.v0(null, i, false), hashMap);
                        deVar.X = true;
                        deVar.S = ii6.M0(2131752293, null);
                        deVar.U = ii6.M0(2131752409, null);
                        o40.v(null, 2131752000, alertDialog$Builder, null);
                    }
                } else {
                    m41.Y().g0(tL_error, false);
                }
                zmcVar.a(null);
                return;
            default:
                if (!(tLObject instanceof TLRPC.TL_payments_paymentFormStarGift)) {
                    if (tL_error == null) {
                        str = "NO_PAYMENT_FORM";
                    } else {
                        str = tL_error.text;
                    }
                    e7b.c(str);
                    zmcVar.a(null);
                    return;
                }
                zmcVar.a((TLRPC.TL_payments_paymentFormStarGift) tLObject);
                return;
        }
    }

    public hi1(TLObject tLObject, zmc zmcVar, TLRPC.TL_error tL_error) {
        this.b = tLObject;
        this.d = zmcVar;
        this.c = tL_error;
    }
}
