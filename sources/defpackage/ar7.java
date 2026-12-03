package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.o;
public final class ar7 implements Runnable {
    public final byte a;
    public final fr7 b;
    public final String c;

    public ar7(fr7 fr7Var, String str, byte b) {
        this.a = b;
        this.b = fr7Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                k11.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                return;
            case 1:
                fr7 fr7Var = this.b;
                ol.g(this.c);
                b41.b0(fr7Var.a).i(of6.M0(2131747009, null)).j();
                return;
            case 2:
                k11.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                return;
            case 3:
                fr7 fr7Var2 = this.b;
                ol.g(this.c);
                b41.b0(fr7Var2.a).i(of6.M0(2131747009, null)).j();
                return;
            case 4:
                this.b.a.presentFragment(new j0d(this.c));
                return;
            case 5:
                fr7 fr7Var3 = this.b;
                String str = this.c;
                String str2 = fr7Var3.a().l4.Q1.f;
                if (TextUtils.isEmpty(str2)) {
                    str2 = "https://tonviewer.com/";
                } else if (!str2.endsWith("/")) {
                    str2 = str2.concat("/");
                }
                Activity parentActivity = fr7Var3.a.getParentActivity();
                k11.w(parentActivity, str2 + Uri.encode(str), false);
                return;
            case 6:
                k11.u(this.b.a.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                return;
            default:
                fr7 fr7Var4 = this.b;
                String str3 = this.c;
                wq7 wq7Var = fr7Var4.a;
                o.c(str3, wq7Var.getCurrentAccount(), (FrameLayout) wq7Var.getFragmentView(), null, fr7Var4.b);
                return;
        }
    }
}
