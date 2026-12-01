package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.o;
public final class hq7 implements Runnable {
    public final byte a;
    public final mq7 b;
    public final String c;

    public hq7(mq7 mq7Var, String str, byte b) {
        this.a = b;
        this.b = mq7Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                y01.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                return;
            case 1:
                mq7 mq7Var = this.b;
                gl.g(this.c);
                p31.b0(mq7Var.a).i(ue6.M0(2131747014, null)).j();
                return;
            case 2:
                y01.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                return;
            case 3:
                mq7 mq7Var2 = this.b;
                gl.g(this.c);
                p31.b0(mq7Var2.a).i(ue6.M0(2131747014, null)).j();
                return;
            case 4:
                this.b.a.presentFragment(new kzc(this.c));
                return;
            case 5:
                mq7 mq7Var3 = this.b;
                String str = this.c;
                String str2 = mq7Var3.a().l4.P1.f;
                if (TextUtils.isEmpty(str2)) {
                    str2 = "https://tonviewer.com/";
                } else if (!str2.endsWith("/")) {
                    str2 = str2.concat("/");
                }
                Activity parentActivity = mq7Var3.a.getParentActivity();
                y01.w(parentActivity, str2 + Uri.encode(str), false);
                return;
            case 6:
                y01.u(this.b.a.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                return;
            default:
                mq7 mq7Var4 = this.b;
                String str3 = this.c;
                dq7 dq7Var = mq7Var4.a;
                o.c(str3, dq7Var.getCurrentAccount(), (FrameLayout) dq7Var.getFragmentView(), null, mq7Var4.b);
                return;
        }
    }
}
