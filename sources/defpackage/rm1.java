package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
public final class rm1 implements Runnable {
    public final byte a;
    public final hw1 b;
    public final String c;

    public rm1(hw1 hw1Var, String str, byte b) {
        this.a = b;
        this.b = hw1Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                hw1 hw1Var = this.b;
                String str = this.c;
                hw1Var.getClass();
                if (str != null && str.length() != 0) {
                    hw1Var.getMessagesController().N4(str, hw1Var.f);
                    return;
                } else {
                    hw1Var.getSendMessagesHelper().q0(gfa.b("/start", hw1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                    return;
                }
            case 1:
                this.b.Ca(this.c);
                return;
            case 2:
                this.b.W8(this.c);
                return;
            case 3:
                this.b.ta(this.c, false);
                return;
            case 4:
                v11.u(this.b.getParentActivity(), "tel:".concat(this.c));
                return;
            case 5:
                hw1 hw1Var2 = this.b;
                am.g(this.c);
                m41.b0(hw1Var2).i(jh6.M0(2131746953, null)).j();
                return;
            case 6:
                this.b.X8(this.c);
                return;
            case 7:
                v11.u(this.b.getParentActivity(), "tel:".concat(this.c));
                return;
            case 8:
                hw1 hw1Var3 = this.b;
                am.g(this.c);
                m41.b0(hw1Var3).i(jh6.M0(2131746953, null)).j();
                return;
            case 9:
                hw1 hw1Var4 = this.b;
                String str2 = this.c;
                hw1Var4.getClass();
                hw1Var4.presentFragment(new p2d(str2));
                return;
            case 10:
                hw1 hw1Var5 = this.b;
                String str3 = this.c;
                String str4 = hw1Var5.getMessagesController().n4.Q1.f;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "https://tonviewer.com/";
                } else if (!str4.endsWith("/")) {
                    str4 = str4.concat("/");
                }
                Activity parentActivity = hw1Var5.getParentActivity();
                v11.w(parentActivity, str4 + Uri.encode(str3), false);
                return;
            default:
                v11.u(this.b.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                return;
        }
    }
}
