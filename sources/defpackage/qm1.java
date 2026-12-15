package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
public final class qm1 implements Runnable {
    public final byte a;
    public final gw1 b;
    public final String c;

    public qm1(gw1 gw1Var, String str, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                gw1 gw1Var = this.b;
                String str = this.c;
                gw1Var.getClass();
                if (str != null && str.length() != 0) {
                    gw1Var.getMessagesController().N4(str, gw1Var.f);
                    return;
                } else {
                    gw1Var.getSendMessagesHelper().q0(pga.b("/start", gw1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                    return;
                }
            case 1:
                this.b.ya(this.c);
                return;
            case 2:
                this.b.S8(this.c);
                return;
            case 3:
                this.b.pa(this.c, false);
                return;
            case 4:
                v11.u(this.b.getParentActivity(), "tel:".concat(this.c));
                return;
            case 5:
                gw1 gw1Var2 = this.b;
                bm.g(this.c);
                m41.b0(gw1Var2).i(ii6.M0(2131746937, null)).j();
                return;
            case 6:
                this.b.T8(this.c);
                return;
            case 7:
                v11.u(this.b.getParentActivity(), "tel:".concat(this.c));
                return;
            case 8:
                gw1 gw1Var3 = this.b;
                bm.g(this.c);
                m41.b0(gw1Var3).i(ii6.M0(2131746937, null)).j();
                return;
            case 9:
                gw1 gw1Var4 = this.b;
                String str2 = this.c;
                gw1Var4.getClass();
                gw1Var4.presentFragment(new v4d(str2));
                return;
            case 10:
                gw1 gw1Var5 = this.b;
                String str3 = this.c;
                String str4 = gw1Var5.getMessagesController().n4.P1.f;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "https://tonviewer.com/";
                } else if (!str4.endsWith("/")) {
                    str4 = str4.concat("/");
                }
                Activity parentActivity = gw1Var5.getParentActivity();
                v11.w(parentActivity, str4 + Uri.encode(str3), false);
                return;
            default:
                v11.u(this.b.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                return;
        }
    }
}
