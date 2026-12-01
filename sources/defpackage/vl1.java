package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
public final class vl1 implements Runnable {
    public final byte a;
    public final ov1 b;
    public final String c;

    public vl1(ov1 ov1Var, String str, byte b) {
        this.a = b;
        this.b = ov1Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ov1 ov1Var = this.b;
                String str = this.c;
                ov1Var.getClass();
                if (str != null && str.length() != 0) {
                    ov1Var.getMessagesController().M4(str, ov1Var.f);
                    return;
                } else {
                    ov1Var.getSendMessagesHelper().q0(ica.b("/start", ov1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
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
                ov1 ov1Var2 = this.b;
                String str2 = this.c;
                ov1Var2.getClass();
                ov1Var2.presentFragment(new kzc(str2));
                return;
            case 5:
                ov1 ov1Var3 = this.b;
                String str3 = this.c;
                String str4 = ov1Var3.getMessagesController().l4.P1.f;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "https://tonviewer.com/";
                } else if (!str4.endsWith("/")) {
                    str4 = str4.concat("/");
                }
                Activity parentActivity = ov1Var3.getParentActivity();
                y01.w(parentActivity, str4 + Uri.encode(str3), false);
                return;
            case 6:
                y01.u(this.b.getParentActivity(), "tel:".concat(this.c));
                return;
            case 7:
                ov1 ov1Var4 = this.b;
                gl.g(this.c);
                p31.b0(ov1Var4).i(ue6.M0(2131747014, null)).j();
                return;
            case 8:
                this.b.V8(this.c);
                return;
            case 9:
                y01.u(this.b.getParentActivity(), "tel:".concat(this.c));
                return;
            case 10:
                ov1 ov1Var5 = this.b;
                gl.g(this.c);
                p31.b0(ov1Var5).i(ue6.M0(2131747014, null)).j();
                return;
            default:
                y01.u(this.b.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                return;
        }
    }
}
