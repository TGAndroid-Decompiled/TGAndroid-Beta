package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.o;
public final class br7 implements Runnable {
    public final byte a;
    public final gr7 b;
    public final String c;

    public br7(gr7 gr7Var, String str, byte b) {
        this.a = b;
        this.b = gr7Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                l11.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                return;
            case 1:
                gr7 gr7Var = this.b;
                pl.g(this.c);
                c41.b0(gr7Var.a).i(qf6.M0(2131747009, null)).j();
                return;
            case 2:
                l11.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                return;
            case 3:
                gr7 gr7Var2 = this.b;
                pl.g(this.c);
                c41.b0(gr7Var2.a).i(qf6.M0(2131747009, null)).j();
                return;
            case 4:
                this.b.a.presentFragment(new k0d(this.c));
                return;
            case 5:
                gr7 gr7Var3 = this.b;
                String str = this.c;
                String str2 = gr7Var3.a().n4.Q1.f;
                if (TextUtils.isEmpty(str2)) {
                    str2 = "https://tonviewer.com/";
                } else if (!str2.endsWith("/")) {
                    str2 = str2.concat("/");
                }
                Activity parentActivity = gr7Var3.a.getParentActivity();
                l11.w(parentActivity, str2 + Uri.encode(str), false);
                return;
            case 6:
                l11.u(this.b.a.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                return;
            default:
                gr7 gr7Var4 = this.b;
                String str3 = this.c;
                xq7 xq7Var = gr7Var4.a;
                o.c(str3, xq7Var.getCurrentAccount(), (FrameLayout) xq7Var.getFragmentView(), null, gr7Var4.b);
                return;
        }
    }
}
