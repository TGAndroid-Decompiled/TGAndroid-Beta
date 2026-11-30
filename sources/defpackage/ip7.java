package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.o;
public final class ip7 implements Runnable {
    public final byte a;
    public final np7 b;
    public final String c;

    public ip7(np7 np7Var, String str, byte b) {
        this.a = b;
        this.b = np7Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                n01.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                return;
            case 1:
                np7 np7Var = this.b;
                hl.g(this.c);
                e31.b0(np7Var.a).i(xd6.M0(2131747014, null)).j();
                return;
            case 2:
                n01.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                return;
            case 3:
                np7 np7Var2 = this.b;
                hl.g(this.c);
                e31.b0(np7Var2.a).i(xd6.M0(2131747014, null)).j();
                return;
            case 4:
                this.b.a.presentFragment(new kyc(this.c));
                return;
            case 5:
                np7 np7Var3 = this.b;
                String str = this.c;
                String str2 = np7Var3.a().l4.P1.f;
                if (TextUtils.isEmpty(str2)) {
                    str2 = "https://tonviewer.com/";
                } else if (!str2.endsWith("/")) {
                    str2 = str2.concat("/");
                }
                Activity parentActivity = np7Var3.a.getParentActivity();
                n01.w(parentActivity, str2 + Uri.encode(str), false);
                return;
            case 6:
                n01.u(this.b.a.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                return;
            default:
                np7 np7Var4 = this.b;
                String str3 = this.c;
                ep7 ep7Var = np7Var4.a;
                o.c(str3, ep7Var.getCurrentAccount(), (FrameLayout) ep7Var.getFragmentView(), null, np7Var4.b);
                return;
        }
    }
}
