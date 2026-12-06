package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.o;
public final class cs7 implements Runnable {
    public final byte a;
    public final hs7 b;
    public final String c;

    public cs7(hs7 hs7Var, String str, byte b) {
        this.a = b;
        this.b = hs7Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                q11.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                return;
            case 1:
                hs7 hs7Var = this.b;
                ul.g(this.c);
                h41.b0(hs7Var.a).i(fg6.M0(2131746970, null)).j();
                return;
            case 2:
                q11.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                return;
            case 3:
                hs7 hs7Var2 = this.b;
                ul.g(this.c);
                h41.b0(hs7Var2.a).i(fg6.M0(2131746970, null)).j();
                return;
            case 4:
                this.b.a.presentFragment(new e2d(this.c));
                return;
            case 5:
                hs7 hs7Var3 = this.b;
                String str = this.c;
                String str2 = hs7Var3.a().n4.R1.f;
                if (TextUtils.isEmpty(str2)) {
                    str2 = "https://tonviewer.com/";
                } else if (!str2.endsWith("/")) {
                    str2 = str2.concat("/");
                }
                Activity parentActivity = hs7Var3.a.getParentActivity();
                q11.w(parentActivity, str2 + Uri.encode(str), false);
                return;
            case 6:
                q11.u(this.b.a.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                return;
            default:
                hs7 hs7Var4 = this.b;
                String str3 = this.c;
                rr7 rr7Var = hs7Var4.a;
                o.c(str3, rr7Var.getCurrentAccount(), (FrameLayout) rr7Var.getFragmentView(), null, hs7Var4.b);
                return;
        }
    }
}
