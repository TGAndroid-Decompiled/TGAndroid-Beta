package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
public final class tm1 implements Runnable {
    public final byte a;
    public final yv1 b;
    public final String c;

    public tm1(yv1 yv1Var, String str, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                yv1 yv1Var = this.b;
                String str = this.c;
                yv1Var.getClass();
                if (str != null && str.length() != 0) {
                    yv1Var.getMessagesController().R4(yv1Var.f, str);
                    return;
                } else {
                    yv1Var.getSendMessagesHelper().q0(mha.c("/start", yv1Var.q6, null, null, null, false, null, null, null, true, 0, 0, null, false));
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
                yv1 yv1Var2 = this.b;
                String str2 = this.c;
                yv1Var2.getClass();
                yv1Var2.presentFragment(new gvf(str2));
                return;
            case 5:
                yv1 yv1Var3 = this.b;
                String str3 = this.c;
                String str4 = (String) yv1Var3.getMessagesController().r4.Y1.g;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "https://tonviewer.com/";
                } else if (!str4.endsWith("/")) {
                    str4 = str4.concat("/");
                }
                Activity parentActivity = yv1Var3.getParentActivity();
                f21.w(parentActivity, str4 + Uri.encode(str3), false);
                return;
            case 6:
                f21.u(this.b.getParentActivity(), "tel:".concat(this.c));
                return;
            case 7:
                yv1 yv1Var4 = this.b;
                nm.g(this.c);
                v41.b0(yv1Var4).i(fj6.M0(2131746827, null)).j();
                return;
            case 8:
                this.b.h9(this.c);
                return;
            case 9:
                f21.u(this.b.getParentActivity(), "tel:".concat(this.c));
                return;
            case 10:
                yv1 yv1Var5 = this.b;
                nm.g(this.c);
                v41.b0(yv1Var5).i(fj6.M0(2131746827, null)).j();
                return;
            default:
                f21.u(this.b.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                return;
        }
    }
}
