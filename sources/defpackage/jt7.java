package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.o;
public final class jt7 implements Runnable {
    public final byte a;
    public final nt7 b;
    public final String c;

    public jt7(nt7 nt7Var, String str, byte b) {
        this.a = b;
        this.b = nt7Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                v11.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                return;
            case 1:
                nt7 nt7Var = this.b;
                bm.g(this.c);
                m41.b0(nt7Var.a).i(kh6.M0(2131746961, null)).j();
                return;
            case 2:
                v11.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                return;
            case 3:
                nt7 nt7Var2 = this.b;
                bm.g(this.c);
                m41.b0(nt7Var2.a).i(kh6.M0(2131746961, null)).j();
                return;
            case 4:
                this.b.a.presentFragment(new a3d(this.c));
                return;
            case 5:
                nt7 nt7Var3 = this.b;
                String str = this.c;
                String str2 = nt7Var3.a().n4.R1.f;
                if (TextUtils.isEmpty(str2)) {
                    str2 = "https://tonviewer.com/";
                } else if (!str2.endsWith("/")) {
                    str2 = str2.concat("/");
                }
                Activity parentActivity = nt7Var3.a.getParentActivity();
                v11.w(parentActivity, str2 + Uri.encode(str), false);
                return;
            case 6:
                v11.u(this.b.a.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                return;
            default:
                nt7 nt7Var4 = this.b;
                String str3 = this.c;
                zs7 zs7Var = nt7Var4.a;
                o.c(str3, zs7Var.getCurrentAccount(), (FrameLayout) zs7Var.getFragmentView(), null, nt7Var4.b);
                return;
        }
    }
}
