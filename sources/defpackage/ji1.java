package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ji1 implements Runnable {
    public final byte a = 1;
    public final TLObject b;
    public final TLRPC.TL_error c;
    public final ubf d;

    public ji1(h7b h7bVar, TLObject tLObject, TLRPC.TL_error tL_error, ubf ubfVar) {
        this.b = tLObject;
        this.c = tL_error;
        this.d = ubfVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        ubf ubfVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        TLObject tLObject = this.b;
        switch (b) {
            case 0:
                if (tLObject != null) {
                    ubfVar.a((ujd) tLObject);
                    return;
                }
                e R = LaunchActivity.R();
                if (tL_error != null && R != null && "CHANNEL_PRIVATE".equals(tL_error.text)) {
                    LaunchActivity launchActivity = LaunchActivity.N1;
                    if (launchActivity == null || !launchActivity.isFinishing()) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, R.getResourceProvider(), R.getContext());
                        String M0 = fj6.M0(2131689472, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = M0;
                        HashMap hashMap = new HashMap();
                        int i = yle.F5;
                        hashMap.put("info1", Integer.valueOf(yle.v0(null, i, false)));
                        hashMap.put("info2", Integer.valueOf(yle.v0(null, i, false)));
                        alertDialog$Builder.l(2131624128, 52, yle.v0(null, i, false), hashMap);
                        zeVar.a0 = true;
                        zeVar.V = fj6.M0(2131752258, null);
                        zeVar.X = fj6.M0(2131752377, null);
                        h50.v(null, 2131751964, alertDialog$Builder, null);
                    }
                } else {
                    v41.Y().g0(tL_error, false);
                }
                ubfVar.a(null);
                return;
            default:
                if (!(tLObject instanceof uhd)) {
                    if (tL_error == null) {
                        str = "NO_PAYMENT_FORM";
                    } else {
                        str = tL_error.text;
                    }
                    h7b.c(str);
                    ubfVar.a(null);
                    return;
                }
                ubfVar.a((uhd) tLObject);
                return;
        }
    }

    public ji1(TLObject tLObject, ubf ubfVar, TLRPC.TL_error tL_error) {
        this.b = tLObject;
        this.d = ubfVar;
        this.c = tL_error;
    }
}
