package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
public final class jm1 implements Runnable {
    public final byte a;
    public final cw1 b;
    public final String c;

    public jm1(cw1 cw1Var, String str, byte b) {
        this.a = b;
        this.b = cw1Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                cw1 cw1Var = this.b;
                String str = this.c;
                cw1Var.getClass();
                if (str != null && str.length() != 0) {
                    cw1Var.getMessagesController().N4(str, cw1Var.f);
                    return;
                } else {
                    cw1Var.getSendMessagesHelper().q0(bda.b("/start", cw1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                    return;
                }
            case 1:
                this.b.Ba(this.c);
                return;
            case 2:
                this.b.V8(this.c);
                return;
            case 3:
                this.b.sa(this.c, false);
                return;
            case 4:
                l11.u(this.b.getParentActivity(), "tel:".concat(this.c));
                return;
            case 5:
                cw1 cw1Var2 = this.b;
                pl.g(this.c);
                c41.b0(cw1Var2).i(qf6.M0(2131747009, null)).j();
                return;
            case 6:
                this.b.W8(this.c);
                return;
            case 7:
                l11.u(this.b.getParentActivity(), "tel:".concat(this.c));
                return;
            case 8:
                cw1 cw1Var3 = this.b;
                pl.g(this.c);
                c41.b0(cw1Var3).i(qf6.M0(2131747009, null)).j();
                return;
            case 9:
                cw1 cw1Var4 = this.b;
                String str2 = this.c;
                cw1Var4.getClass();
                cw1Var4.presentFragment(new k0d(str2));
                return;
            case 10:
                cw1 cw1Var5 = this.b;
                String str3 = this.c;
                String str4 = cw1Var5.getMessagesController().n4.Q1.f;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "https://tonviewer.com/";
                } else if (!str4.endsWith("/")) {
                    str4 = str4.concat("/");
                }
                Activity parentActivity = cw1Var5.getParentActivity();
                l11.w(parentActivity, str4 + Uri.encode(str3), false);
                return;
            default:
                l11.u(this.b.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                return;
        }
    }
}
