package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.o;
public final class tt7 implements Runnable {
    public final byte a;
    public final yt7 b;
    public final String c;

    public tt7(yt7 yt7Var, String str, byte b) {
        this.a = b;
        this.b = yt7Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                v11.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                return;
            case 1:
                yt7 yt7Var = this.b;
                bm.g(this.c);
                m41.b0(yt7Var.a).i(fi6.M0(2131746937, null)).j();
                return;
            case 2:
                v11.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                return;
            case 3:
                yt7 yt7Var2 = this.b;
                bm.g(this.c);
                m41.b0(yt7Var2.a).i(fi6.M0(2131746937, null)).j();
                return;
            case 4:
                this.b.a.presentFragment(new j4d(this.c));
                return;
            case 5:
                yt7 yt7Var3 = this.b;
                String str = this.c;
                String str2 = yt7Var3.a().n4.P1.f;
                if (TextUtils.isEmpty(str2)) {
                    str2 = "https://tonviewer.com/";
                } else if (!str2.endsWith("/")) {
                    str2 = str2.concat("/");
                }
                Activity parentActivity = yt7Var3.a.getParentActivity();
                v11.w(parentActivity, str2 + Uri.encode(str), false);
                return;
            case 6:
                v11.u(this.b.a.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                return;
            default:
                yt7 yt7Var4 = this.b;
                String str3 = this.c;
                jt7 jt7Var = yt7Var4.a;
                o.c(str3, jt7Var.getCurrentAccount(), (FrameLayout) jt7Var.getFragmentView(), null, yt7Var4.b);
                return;
        }
    }
}
