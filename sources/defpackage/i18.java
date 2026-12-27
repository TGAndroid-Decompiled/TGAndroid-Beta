package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.o;
public final class i18 implements Runnable {
    public final byte a;
    public final m18 b;
    public final String c;

    public i18(m18 m18Var, String str, byte b) {
        this.a = b;
        this.b = m18Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                g31.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                return;
            case 1:
                m18 m18Var = this.b;
                an.g(this.c);
                x51.b0(m18Var.a).i(qo6.M0(2131746860, null)).j();
                return;
            case 2:
                g31.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                return;
            case 3:
                m18 m18Var2 = this.b;
                an.g(this.c);
                x51.b0(m18Var2.a).i(qo6.M0(2131746860, null)).j();
                return;
            case 4:
                this.b.a.presentFragment(new c1f(this.c));
                return;
            case 5:
                m18 m18Var3 = this.b;
                String str = this.c;
                String str2 = m18Var3.a().r4.X1.f;
                if (TextUtils.isEmpty(str2)) {
                    str2 = "https://tonviewer.com/";
                } else if (!str2.endsWith("/")) {
                    str2 = str2.concat("/");
                }
                Activity parentActivity = m18Var3.a.getParentActivity();
                g31.w(parentActivity, str2 + Uri.encode(str), false);
                return;
            case 6:
                g31.u(this.b.a.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                return;
            default:
                m18 m18Var4 = this.b;
                String str3 = this.c;
                y08 y08Var = m18Var4.a;
                o.c(str3, y08Var.getCurrentAccount(), (FrameLayout) y08Var.getFragmentView(), null, m18Var4.b);
                return;
        }
    }
}
