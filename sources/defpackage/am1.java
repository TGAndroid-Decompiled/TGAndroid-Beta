package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
public final class am1 implements Runnable {
    public final byte a;
    public final wu1 b;
    public final String c;

    public am1(wu1 wu1Var, String str, byte b) {
        this.a = b;
        this.b = wu1Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                wu1 wu1Var = this.b;
                String str = this.c;
                wu1Var.getClass();
                if (str != null && str.length() != 0) {
                    wu1Var.getMessagesController().R4(wu1Var.f, str);
                    return;
                } else {
                    wu1Var.getSendMessagesHelper().q0(fba.d("/start", wu1Var.q6, null, null, null, false, null, null, null, true, 0, 0, null, false));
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
                wu1 wu1Var2 = this.b;
                String str2 = this.c;
                wu1Var2.getClass();
                wu1Var2.presentFragment(new e3g(str2));
                return;
            case 5:
                wu1 wu1Var3 = this.b;
                String str3 = this.c;
                String str4 = (String) wu1Var3.getMessagesController().r4.Y1.g;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "https://tonviewer.com/";
                } else if (!str4.endsWith("/")) {
                    str4 = str4.concat("/");
                }
                Activity parentActivity = wu1Var3.getParentActivity();
                j4h.w(parentActivity, str4 + Uri.encode(str3), false);
                return;
            case 6:
                j4h.u(this.b.getParentActivity(), "tel:".concat(this.c));
                return;
            case 7:
                wu1 wu1Var4 = this.b;
                pm.g(this.c);
                j41.b0(wu1Var4).i(rf6.M0(2131746827, null)).j();
                return;
            case 8:
                this.b.h9(this.c);
                return;
            case 9:
                j4h.u(this.b.getParentActivity(), "tel:".concat(this.c));
                return;
            case 10:
                wu1 wu1Var5 = this.b;
                pm.g(this.c);
                j41.b0(wu1Var5).i(rf6.M0(2131746827, null)).j();
                return;
            default:
                j4h.u(this.b.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                return;
        }
    }
}
