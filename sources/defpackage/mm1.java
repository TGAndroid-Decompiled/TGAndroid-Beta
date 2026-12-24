package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
public final class mm1 implements Runnable {
    public final byte a;
    public final zv1 b;
    public final String c;

    public mm1(zv1 zv1Var, String str, byte b) {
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
                    zv1Var.getMessagesController().P4(str, zv1Var.f);
                    return;
                } else {
                    zv1Var.getSendMessagesHelper().q0(nia.b("/start", zv1Var.m6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                    return;
                }
            case 1:
                this.b.Aa(this.c);
                return;
            case 2:
                this.b.U8(this.c);
                return;
            case 3:
                this.b.ra(this.c, false);
                return;
            case 4:
                zv1 zv1Var2 = this.b;
                String str2 = this.c;
                zv1Var2.getClass();
                zv1Var2.presentFragment(new e8d(str2));
                return;
            case 5:
                zv1 zv1Var3 = this.b;
                String str3 = this.c;
                String str4 = zv1Var3.getMessagesController().n4.V1.f;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "https://tonviewer.com/";
                } else if (!str4.endsWith("/")) {
                    str4 = str4.concat("/");
                }
                Activity parentActivity = zv1Var3.getParentActivity();
                s11.w(parentActivity, str4 + Uri.encode(str3), false);
                return;
            case 6:
                s11.u(this.b.getParentActivity(), "tel:".concat(this.c));
                return;
            case 7:
                zv1 zv1Var4 = this.b;
                bm.g(this.c);
                j41.b0(zv1Var4).i(wi6.M0(2131746888, null)).j();
                return;
            case 8:
                this.b.V8(this.c);
                return;
            case 9:
                s11.u(this.b.getParentActivity(), "tel:".concat(this.c));
                return;
            case 10:
                zv1 zv1Var5 = this.b;
                bm.g(this.c);
                j41.b0(zv1Var5).i(wi6.M0(2131746888, null)).j();
                return;
            default:
                s11.u(this.b.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                return;
        }
    }
}
