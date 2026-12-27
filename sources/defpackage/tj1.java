package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class tj1 implements Runnable {
    public final byte a = 0;
    public final TLObject b;
    public final TLRPC.TL_error c;
    public final qhe d;

    public tj1(sgb sgbVar, TLObject tLObject, TLRPC.TL_error tL_error, qhe qheVar) {
        this.b = tLObject;
        this.c = tL_error;
        this.d = qheVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        qhe qheVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        TLObject tLObject = this.b;
        switch (b) {
            case 0:
                if (tLObject != null) {
                    qheVar.a((opc) tLObject);
                    return;
                }
                e R = LaunchActivity.R();
                if (tL_error != null && R != null && "CHANNEL_PRIVATE".equals(tL_error.text)) {
                    LaunchActivity launchActivity = LaunchActivity.N1;
                    if (launchActivity == null || !launchActivity.isFinishing()) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, R.getResourceProvider(), R.getContext());
                        String M0 = qo6.M0(2131689472, null);
                        df dfVar = alertDialog$Builder.a;
                        dfVar.V = M0;
                        HashMap hashMap = new HashMap();
                        int i = ord.F5;
                        hashMap.put("info1", Integer.valueOf(ord.v0(null, i, false)));
                        hashMap.put("info2", Integer.valueOf(ord.v0(null, i, false)));
                        alertDialog$Builder.l(2131624128, 52, ord.v0(null, i, false), hashMap);
                        dfVar.a0 = true;
                        dfVar.V = qo6.M0(2131752258, null);
                        dfVar.X = qo6.M0(2131752377, null);
                        w50.v(null, 2131751964, alertDialog$Builder, null);
                    }
                } else {
                    x51.Y().g0(tL_error, false);
                }
                qheVar.a(null);
                return;
            default:
                if (!(tLObject instanceof TLRPC.TL_payments_paymentFormStarGift)) {
                    if (tL_error == null) {
                        str = "NO_PAYMENT_FORM";
                    } else {
                        str = tL_error.text;
                    }
                    sgb.c(str);
                    qheVar.a(null);
                    return;
                }
                qheVar.a((TLRPC.TL_payments_paymentFormStarGift) tLObject);
                return;
        }
    }

    public tj1(TLObject tLObject, qhe qheVar, TLRPC.TL_error tL_error) {
        this.b = tLObject;
        this.d = qheVar;
        this.c = tL_error;
    }
}
