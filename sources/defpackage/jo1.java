package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
public final class jo1 implements Runnable {
    public final byte a;
    public final yx1 b;
    public final String c;

    public jo1(yx1 yx1Var, String str, byte b) {
        this.a = b;
        this.b = yx1Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                yx1 yx1Var = this.b;
                String str = this.c;
                yx1Var.getClass();
                if (str != null && str.length() != 0) {
                    yx1Var.getMessagesController().R4(str, yx1Var.f);
                    return;
                } else {
                    yx1Var.getSendMessagesHelper().q0(cqa.b("/start", yx1Var.p6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                    return;
                }
            case 1:
                this.b.Ia(this.c);
                return;
            case 2:
                this.b.c9(this.c);
                return;
            case 3:
                this.b.za(this.c, false);
                return;
            case 4:
                yx1 yx1Var2 = this.b;
                String str2 = this.c;
                yx1Var2.getClass();
                yx1Var2.presentFragment(new thd(str2));
                return;
            case 5:
                yx1 yx1Var3 = this.b;
                String str3 = this.c;
                String str4 = yx1Var3.getMessagesController().r4.V1.f;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "https://tonviewer.com/";
                } else if (!str4.endsWith("/")) {
                    str4 = str4.concat("/");
                }
                Activity parentActivity = yx1Var3.getParentActivity();
                m31.w(parentActivity, str4 + Uri.encode(str3), false);
                return;
            case 6:
                m31.u(this.b.getParentActivity(), "tel:".concat(this.c));
                return;
            case 7:
                yx1 yx1Var4 = this.b;
                cn.g(this.c);
                d61.b0(yx1Var4).i(xo6.M0(2131746857, null)).j();
                return;
            case 8:
                this.b.d9(this.c);
                return;
            case 9:
                m31.u(this.b.getParentActivity(), "tel:".concat(this.c));
                return;
            case 10:
                yx1 yx1Var5 = this.b;
                cn.g(this.c);
                d61.b0(yx1Var5).i(xo6.M0(2131746857, null)).j();
                return;
            default:
                m31.u(this.b.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                return;
        }
    }
}
