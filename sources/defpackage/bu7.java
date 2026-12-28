package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.l;
public final class bu7 implements Runnable {
    public final byte a;
    public final gu7 b;
    public final String c;

    public bu7(gu7 gu7Var, String str, byte b) {
        this.a = b;
        this.b = gu7Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.a.presentFragment(new nrf(this.c));
                return;
            case 1:
                gu7 gu7Var = this.b;
                String str = this.c;
                st7 st7Var = gu7Var.a;
                l.c(str, st7Var.getCurrentAccount(), (FrameLayout) st7Var.getFragmentView(), null, gu7Var.b);
                return;
            case 2:
                e21.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                return;
            case 3:
                gu7 gu7Var2 = this.b;
                nm.g(this.c);
                u41.b0(gu7Var2.a).i(ki6.M0(2131746860, null)).j();
                return;
            case 4:
                e21.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                return;
            case 5:
                gu7 gu7Var3 = this.b;
                nm.g(this.c);
                u41.b0(gu7Var3.a).i(ki6.M0(2131746860, null)).j();
                return;
            case 6:
                gu7 gu7Var4 = this.b;
                String str2 = this.c;
                String str3 = (String) gu7Var4.a().r4.W1.g;
                if (TextUtils.isEmpty(str3)) {
                    str3 = "https://tonviewer.com/";
                } else if (!str3.endsWith("/")) {
                    str3 = str3.concat("/");
                }
                Activity parentActivity = gu7Var4.a.getParentActivity();
                e21.w(parentActivity, str3 + Uri.encode(str2), false);
                return;
            default:
                e21.u(this.b.a.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                return;
        }
    }
}
