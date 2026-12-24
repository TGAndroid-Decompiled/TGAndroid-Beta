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
    public final cqc d;

    public ei1(a9b a9bVar, TLObject tLObject, TLRPC.TL_error tL_error, cqc cqcVar) {
        this.b = tLObject;
        this.c = tL_error;
        this.d = cqcVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        cqc cqcVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        TLObject tLObject = this.b;
        switch (b) {
            case 0:
                if (tLObject != null) {
                    cqcVar.a((TL_stories.TL_premium_boostsStatus) tLObject);
                    return;
                }
                e R = LaunchActivity.R();
                if (tL_error != null && R != null && "CHANNEL_PRIVATE".equals(tL_error.text)) {
                    LaunchActivity launchActivity = LaunchActivity.L1;
                    if (launchActivity == null || !launchActivity.isFinishing()) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, R.getResourceProvider(), R.getContext());
                        String M0 = wi6.M0(2131689472, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        HashMap hashMap = new HashMap();
                        int i = p0c.F5;
                        hashMap.put("info1", Integer.valueOf(p0c.v0(null, i, false)));
                        hashMap.put("info2", Integer.valueOf(p0c.v0(null, i, false)));
                        alertDialog$Builder.l(2131624112, 52, p0c.v0(null, i, false), hashMap);
                        deVar.X = true;
                        deVar.S = wi6.M0(2131752290, null);
                        deVar.U = wi6.M0(2131752409, null);
                        o40.v(null, 2131751997, alertDialog$Builder, null);
                    }
                } else {
                    j41.Y().g0(tL_error, false);
                }
                cqcVar.a(null);
                return;
            default:
                if (!(tLObject instanceof TLRPC.TL_payments_paymentFormStarGift)) {
                    if (tL_error == null) {
                        str = "NO_PAYMENT_FORM";
                    } else {
                        str = tL_error.text;
                    }
                    a9b.c(str);
                    cqcVar.a(null);
                    return;
                }
                cqcVar.a((TLRPC.TL_payments_paymentFormStarGift) tLObject);
                return;
        }
    }

    public ei1(TLObject tLObject, cqc cqcVar, TLRPC.TL_error tL_error) {
        this.b = tLObject;
        this.d = cqcVar;
        this.c = tL_error;
    }
}
