package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
public final class ln1 implements Runnable {
    public final byte a;
    public final zw1 b;
    public final String c;

    public ln1(zw1 zw1Var, String str, byte b) {
        this.a = b;
        this.b = zw1Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                zw1 zw1Var = this.b;
                String str = this.c;
                zw1Var.getClass();
                if (str != null && str.length() != 0) {
                    zw1Var.getMessagesController().N4(str, zw1Var.f);
                    return;
                } else {
                    zw1Var.getSendMessagesHelper().q0(loa.b("/start", zw1Var.o6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                    return;
                }
            case 1:
                this.b.Fa(this.c);
                return;
            case 2:
                this.b.Z8(this.c);
                return;
            case 3:
                this.b.wa(this.c, false);
                return;
            case 4:
                zw1 zw1Var2 = this.b;
                String str2 = this.c;
                zw1Var2.getClass();
                zw1Var2.presentFragment(new ffd(str2));
                return;
            case 5:
                zw1 zw1Var3 = this.b;
                String str3 = this.c;
                String str4 = zw1Var3.getMessagesController().q4.Q1.f;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "https://tonviewer.com/";
                } else if (!str4.endsWith("/")) {
                    str4 = str4.concat("/");
                }
                Activity parentActivity = zw1Var3.getParentActivity();
                l21.w(parentActivity, str4 + Uri.encode(str3), false);
                return;
            case 6:
                l21.u(this.b.getParentActivity(), "tel:".concat(this.c));
                return;
            case 7:
                zw1 zw1Var4 = this.b;
                cm.g(this.c);
                d51.b0(zw1Var4).i(on6.M0(2131746901, null)).j();
                return;
            case 8:
                this.b.a9(this.c);
                return;
            case 9:
                l21.u(this.b.getParentActivity(), "tel:".concat(this.c));
                return;
            case 10:
                zw1 zw1Var5 = this.b;
                cm.g(this.c);
                d51.b0(zw1Var5).i(on6.M0(2131746901, null)).j();
                return;
            default:
                l21.u(this.b.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                return;
        }
    }
}
