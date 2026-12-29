package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
public final class hv7 implements Runnable {
    public final byte a;
    public final ov7 b;
    public final String c;

    public hv7(ov7 ov7Var, String str, byte b) {
        this.a = b;
        this.b = ov7Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.k(new gvf(this.c));
                return;
            case 1:
                ov7 ov7Var = this.b;
                String str = this.c;
                String str2 = (String) ov7Var.d().r4.Y1.g;
                if (TextUtils.isEmpty(str2)) {
                    str2 = "https://tonviewer.com/";
                } else if (!str2.endsWith("/")) {
                    str2 = str2.concat("/");
                }
                Context context = ov7Var.a.getContext();
                f21.w(context, str2 + Uri.encode(str), false);
                return;
            case 2:
                ov7 ov7Var2 = this.b;
                String str3 = this.c;
                ov7Var2.a();
                f21.u(ov7Var2.a.getContext(), "https://fragment.com/username/".concat(str3));
                return;
            case 3:
                f21.u(this.b.a.getContext(), "tel:".concat(this.c));
                return;
            case 4:
                ov7 ov7Var3 = this.b;
                nm.g(this.c);
                ov7Var3.c().i(fj6.M0(2131746827, null)).j();
                return;
            case 5:
                f21.u(this.b.a.getContext(), "tel:".concat(this.c));
                return;
            default:
                ov7 ov7Var4 = this.b;
                nm.g(this.c);
                ov7Var4.c().i(fj6.M0(2131746827, null)).j();
                return;
        }
    }
}
