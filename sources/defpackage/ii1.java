package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ii1 implements Runnable {
    public final byte a = 1;
    public final TLObject b;
    public final TLRPC.TL_error c;
    public final d8f d;

    public ii1(o5b o5bVar, TLObject tLObject, TLRPC.TL_error tL_error, d8f d8fVar) {
        this.b = tLObject;
        this.c = tL_error;
        this.d = d8fVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        d8f d8fVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        TLObject tLObject = this.b;
        switch (b) {
            case 0:
                if (tLObject != null) {
                    d8fVar.a((ahd) tLObject);
                    return;
                }
                e R = LaunchActivity.R();
                if (tL_error != null && R != null && "CHANNEL_PRIVATE".equals(tL_error.text)) {
                    LaunchActivity launchActivity = LaunchActivity.N1;
                    if (launchActivity == null || !launchActivity.isFinishing()) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, R.getResourceProvider(), R.getContext());
                        String M0 = ki6.M0(2131689472, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = M0;
                        HashMap hashMap = new HashMap();
                        int i = aje.F5;
                        hashMap.put("info1", Integer.valueOf(aje.v0(null, i, false)));
                        hashMap.put("info2", Integer.valueOf(aje.v0(null, i, false)));
                        alertDialog$Builder.l(2131624128, 52, aje.v0(null, i, false), hashMap);
                        zeVar.a0 = true;
                        zeVar.V = ki6.M0(2131752258, null);
                        zeVar.X = ki6.M0(2131752377, null);
                        h50.v(null, 2131751964, alertDialog$Builder, null);
                    }
                } else {
                    u41.Y().g0(tL_error, false);
                }
                d8fVar.a(null);
                return;
            default:
                if (!(tLObject instanceof afd)) {
                    if (tL_error == null) {
                        str = "NO_PAYMENT_FORM";
                    } else {
                        str = tL_error.text;
                    }
                    o5b.c(str);
                    d8fVar.a(null);
                    return;
                }
                d8fVar.a((afd) tLObject);
                return;
        }
    }

    public ii1(TLObject tLObject, d8f d8fVar, TLRPC.TL_error tL_error) {
        this.b = tLObject;
        this.d = d8fVar;
        this.c = tL_error;
    }
}
