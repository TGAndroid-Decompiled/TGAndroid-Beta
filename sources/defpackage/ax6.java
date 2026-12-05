package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
public final class ax6 {
    public String a;
    public Uri b;
    public final bx6 c = new bx6();
    public final ex6 d = new ex6();
    public final List e = Collections.EMPTY_LIST;
    public final rs5 f;
    public final long g;
    public final gx6 h;
    public jx6 i;

    public ax6() {
        ps5 ps5Var = rs5.b;
        this.f = yf9.e;
        this.h = new gx6();
        this.i = jx6.d;
        this.g = -9223372036854775807L;
    }

    public final nx6 a() {
        boolean z;
        ix6 ix6Var;
        ex6 ex6Var = this.d;
        if (ex6Var.b != null && ex6Var.a == null) {
            z = false;
        } else {
            z = true;
        }
        q4f.p(z);
        Uri uri = this.b;
        fx6 fx6Var = null;
        if (uri != null) {
            if (ex6Var.a != null) {
                fx6Var = new fx6(ex6Var);
            }
            ix6Var = new ix6(uri, null, fx6Var, null, this.e, null, this.f, this.g);
        } else {
            ix6Var = null;
        }
        String str = this.a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        bx6 bx6Var = this.c;
        bx6Var.getClass();
        ?? cx6Var = new cx6(bx6Var);
        gx6 gx6Var = this.h;
        gx6Var.getClass();
        return new nx6(str2, cx6Var, ix6Var, new hx6(gx6Var), vx6.M, this.i);
    }
}
