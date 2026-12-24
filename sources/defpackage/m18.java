package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.o;
public final class m18 implements Runnable {
    public final byte a;
    public final r18 b;
    public final String c;

    public m18(r18 r18Var, String str, byte b) {
        this.a = b;
        this.b = r18Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                m31.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                return;
            case 1:
                r18 r18Var = this.b;
                cn.g(this.c);
                d61.b0(r18Var.a).i(xo6.M0(2131746857, null)).j();
                return;
            case 2:
                m31.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                return;
            case 3:
                r18 r18Var2 = this.b;
                cn.g(this.c);
                d61.b0(r18Var2.a).i(xo6.M0(2131746857, null)).j();
                return;
            case 4:
                this.b.a.presentFragment(new thd(this.c));
                return;
            case 5:
                r18 r18Var3 = this.b;
                String str = this.c;
                String str2 = r18Var3.a().r4.V1.f;
                if (TextUtils.isEmpty(str2)) {
                    str2 = "https://tonviewer.com/";
                } else if (!str2.endsWith("/")) {
                    str2 = str2.concat("/");
                }
                Activity parentActivity = r18Var3.a.getParentActivity();
                m31.w(parentActivity, str2 + Uri.encode(str), false);
                return;
            case 6:
                m31.u(this.b.a.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                return;
            default:
                r18 r18Var4 = this.b;
                String str3 = this.c;
                c18 c18Var = r18Var4.a;
                o.c(str3, c18Var.getCurrentAccount(), (FrameLayout) c18Var.getFragmentView(), null, r18Var4.b);
                return;
        }
    }
}
