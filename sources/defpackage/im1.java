package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
public final class im1 implements Runnable {
    public final byte a;
    public final bw1 b;
    public final String c;

    public im1(bw1 bw1Var, String str, byte b) {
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
                    bw1Var.getMessagesController().L4(str, bw1Var.f);
                    return;
                } else {
                    bw1Var.getSendMessagesHelper().q0(ada.b("/start", bw1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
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
                bw1 bw1Var2 = this.b;
                String str2 = this.c;
                bw1Var2.getClass();
                bw1Var2.presentFragment(new j0d(str2));
                return;
            case 5:
                bw1 bw1Var3 = this.b;
                String str3 = this.c;
                String str4 = bw1Var3.getMessagesController().l4.Q1.f;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "https://tonviewer.com/";
                } else if (!str4.endsWith("/")) {
                    str4 = str4.concat("/");
                }
                Activity parentActivity = bw1Var3.getParentActivity();
                k11.w(parentActivity, str4 + Uri.encode(str3), false);
                return;
            case 6:
                k11.u(this.b.getParentActivity(), "tel:".concat(this.c));
                return;
            case 7:
                bw1 bw1Var4 = this.b;
                ol.g(this.c);
                b41.b0(bw1Var4).i(of6.M0(2131747009, null)).j();
                return;
            case 8:
                this.b.W8(this.c);
                return;
            case 9:
                k11.u(this.b.getParentActivity(), "tel:".concat(this.c));
                return;
            case 10:
                bw1 bw1Var5 = this.b;
                ol.g(this.c);
                b41.b0(bw1Var5).i(of6.M0(2131747009, null)).j();
                return;
            default:
                k11.u(this.b.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                return;
        }
    }
}
