package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
public final class hm1 implements Runnable {
    public final byte a;
    public final zv1 b;
    public final String c;

    public hm1(zv1 zv1Var, String str, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                zv1 zv1Var = this.b;
                String str = this.c;
                zv1Var.getClass();
                if (str != null && str.length() != 0) {
                    zv1Var.getMessagesController().N4(str, zv1Var.f);
                    return;
                } else {
                    zv1Var.getSendMessagesHelper().q0(haa.b("/start", zv1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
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
                zv1 zv1Var2 = this.b;
                String str2 = this.c;
                zv1Var2.getClass();
                zv1Var2.presentFragment(new jxc(str2));
                return;
            case 5:
                zv1 zv1Var3 = this.b;
                String str3 = this.c;
                String str4 = zv1Var3.getMessagesController().m4.O1.f;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "https://tonviewer.com/";
                } else if (!str4.endsWith("/")) {
                    str4 = str4.concat("/");
                }
                Activity parentActivity = zv1Var3.getParentActivity();
                m11.w(parentActivity, str4 + Uri.encode(str3), false);
                return;
            case 6:
                m11.u(this.b.getParentActivity(), "tel:".concat(this.c));
                return;
            case 7:
                zv1 zv1Var4 = this.b;
                hm.g(this.c);
                d41.b0(zv1Var4).i(nd6.M0(2131746990, null)).j();
                return;
            case 8:
                this.b.X8(this.c);
                return;
            case 9:
                m11.u(this.b.getParentActivity(), "tel:".concat(this.c));
                return;
            case 10:
                zv1 zv1Var5 = this.b;
                hm.g(this.c);
                d41.b0(zv1Var5).i(nd6.M0(2131746990, null)).j();
                return;
            default:
                m11.u(this.b.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                return;
        }
    }
}
