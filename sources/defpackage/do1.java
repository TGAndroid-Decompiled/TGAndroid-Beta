package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
public final class do1 implements Runnable {
    public final byte a;
    public final rx1 b;
    public final String c;

    public do1(rx1 rx1Var, String str, byte b) {
        this.a = b;
        this.b = rx1Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                rx1 rx1Var = this.b;
                String str = this.c;
                rx1Var.getClass();
                if (str != null && str.length() != 0) {
                    rx1Var.getMessagesController().T4(str, rx1Var.f);
                    return;
                } else {
                    rx1Var.getSendMessagesHelper().q0(upa.b("/start", rx1Var.q6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                    return;
                }
            case 1:
                this.b.Ma(this.c);
                return;
            case 2:
                this.b.g9(this.c);
                return;
            case 3:
                this.b.Da(this.c, false);
                return;
            case 4:
                rx1 rx1Var2 = this.b;
                String str2 = this.c;
                rx1Var2.getClass();
                rx1Var2.presentFragment(new c1f(str2));
                return;
            case 5:
                rx1 rx1Var3 = this.b;
                String str3 = this.c;
                String str4 = rx1Var3.getMessagesController().r4.X1.f;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "https://tonviewer.com/";
                } else if (!str4.endsWith("/")) {
                    str4 = str4.concat("/");
                }
                Activity parentActivity = rx1Var3.getParentActivity();
                g31.w(parentActivity, str4 + Uri.encode(str3), false);
                return;
            case 6:
                g31.u(this.b.getParentActivity(), "tel:".concat(this.c));
                return;
            case 7:
                rx1 rx1Var4 = this.b;
                an.g(this.c);
                x51.b0(rx1Var4).i(qo6.M0(2131746860, null)).j();
                return;
            case 8:
                this.b.h9(this.c);
                return;
            case 9:
                g31.u(this.b.getParentActivity(), "tel:".concat(this.c));
                return;
            case 10:
                rx1 rx1Var5 = this.b;
                an.g(this.c);
                x51.b0(rx1Var5).i(qo6.M0(2131746860, null)).j();
                return;
            default:
                g31.u(this.b.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                return;
        }
    }
}
