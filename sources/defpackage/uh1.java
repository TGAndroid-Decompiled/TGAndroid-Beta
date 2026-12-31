package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class uh1 implements Runnable {
    public final byte a = 1;
    public final TLObject b;
    public final jxb c;
    public final yjf d;

    public uh1(l0b l0bVar, TLObject tLObject, jxb jxbVar, yjf yjfVar) {
        this.b = tLObject;
        this.c = jxbVar;
        this.d = yjfVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        yjf yjfVar = this.d;
        jxb jxbVar = this.c;
        TLObject tLObject = this.b;
        switch (b) {
            case 0:
                if (tLObject != null) {
                    yjfVar.a((osd) tLObject);
                    return;
                }
                e R = LaunchActivity.R();
                if (jxbVar != null && R != null && "CHANNEL_PRIVATE".equals(jxbVar.text)) {
                    LaunchActivity launchActivity = LaunchActivity.N1;
                    if (launchActivity == null || !launchActivity.isFinishing()) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, R.getResourceProvider(), R.getContext());
                        String M0 = rf6.M0(2131689472, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = M0;
                        HashMap hashMap = new HashMap();
                        int i = ave.F5;
                        hashMap.put("info1", Integer.valueOf(ave.v0(null, i, false)));
                        hashMap.put("info2", Integer.valueOf(ave.v0(null, i, false)));
                        alertDialog$Builder.l(2131624128, 52, ave.v0(null, i, false), hashMap);
                        bfVar.a0 = true;
                        bfVar.V = rf6.M0(2131752258, null);
                        bfVar.X = rf6.M0(2131752377, null);
                        c50.v(null, 2131751964, alertDialog$Builder, null);
                    }
                } else {
                    j41.Y().f0(jxbVar, false);
                }
                yjfVar.a(null);
                return;
            default:
                if (!(tLObject instanceof jqd)) {
                    if (jxbVar == null) {
                        str = "NO_PAYMENT_FORM";
                    } else {
                        str = jxbVar.text;
                    }
                    l0b.c(str);
                    yjfVar.a(null);
                    return;
                }
                yjfVar.a((jqd) tLObject);
                return;
        }
    }

    public uh1(TLObject tLObject, yjf yjfVar, jxb jxbVar) {
        this.b = tLObject;
        this.d = yjfVar;
        this.c = jxbVar;
    }
}
