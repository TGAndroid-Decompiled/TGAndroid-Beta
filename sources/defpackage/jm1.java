package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
public final class jm1 implements Runnable {
    public final byte a;
    public final bw1 b;
    public final String c;

    public jm1(bw1 bw1Var, String str, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                bw1 bw1Var = this.b;
                String str = this.c;
                bw1Var.getClass();
                if (str != null && str.length() != 0) {
                    bw1Var.getMessagesController().N4(str, bw1Var.f);
                    return;
                } else {
                    bw1Var.getSendMessagesHelper().q0(iea.b("/start", bw1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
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
                bw1 bw1Var2 = this.b;
                pl.g(this.c);
                c41.b0(bw1Var2).i(ag6.M0(2131746969, null)).j();
                return;
            case 6:
                this.b.W8(this.c);
                return;
            case 7:
                l11.u(this.b.getParentActivity(), "tel:".concat(this.c));
                return;
            case 8:
                bw1 bw1Var3 = this.b;
                pl.g(this.c);
                c41.b0(bw1Var3).i(ag6.M0(2131746969, null)).j();
                return;
            case 9:
                bw1 bw1Var4 = this.b;
                String str2 = this.c;
                bw1Var4.getClass();
                bw1Var4.presentFragment(new x1d(str2));
                return;
            case 10:
                bw1 bw1Var5 = this.b;
                String str3 = this.c;
                String str4 = bw1Var5.getMessagesController().n4.R1.f;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "https://tonviewer.com/";
                } else if (!str4.endsWith("/")) {
                    str4 = str4.concat("/");
                }
                Activity parentActivity = bw1Var5.getParentActivity();
                l11.w(parentActivity, str4 + Uri.encode(str3), false);
                return;
            default:
                l11.u(this.b.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                return;
        }
    }
}
