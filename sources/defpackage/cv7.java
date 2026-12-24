package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.o;
public final class cv7 implements Runnable {
    public final byte a;
    public final hv7 b;
    public final String c;

    public cv7(hv7 hv7Var, String str, byte b) {
        this.a = b;
        this.b = hv7Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                s11.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                return;
            case 1:
                hv7 hv7Var = this.b;
                bm.g(this.c);
                j41.b0(hv7Var.a).i(wi6.M0(2131746888, null)).j();
                return;
            case 2:
                s11.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                return;
            case 3:
                hv7 hv7Var2 = this.b;
                bm.g(this.c);
                j41.b0(hv7Var2.a).i(wi6.M0(2131746888, null)).j();
                return;
            case 4:
                this.b.a.presentFragment(new e8d(this.c));
                return;
            case 5:
                hv7 hv7Var3 = this.b;
                String str = this.c;
                String str2 = hv7Var3.a().n4.V1.f;
                if (TextUtils.isEmpty(str2)) {
                    str2 = "https://tonviewer.com/";
                } else if (!str2.endsWith("/")) {
                    str2 = str2.concat("/");
                }
                Activity parentActivity = hv7Var3.a.getParentActivity();
                s11.w(parentActivity, str2 + Uri.encode(str), false);
                return;
            case 6:
                s11.u(this.b.a.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                return;
            default:
                hv7 hv7Var4 = this.b;
                String str3 = this.c;
                su7 su7Var = hv7Var4.a;
                o.c(str3, su7Var.getCurrentAccount(), (FrameLayout) su7Var.getFragmentView(), null, hv7Var4.b);
                return;
        }
    }
}
