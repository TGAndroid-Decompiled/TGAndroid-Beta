package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
public final class gx6 {
    public String a;
    public Uri b;
    public final hx6 c = new hx6();
    public final kx6 d = new kx6();
    public final List e = Collections.EMPTY_LIST;
    public final ys5 f;
    public final long g;
    public final mx6 h;
    public px6 i;

    public gx6() {
        ws5 ws5Var = ys5.b;
        this.f = ig9.e;
        this.h = new mx6();
        this.i = px6.d;
        this.g = -9223372036854775807L;
    }

    public final tx6 a() {
        boolean z;
        ox6 ox6Var;
        kx6 kx6Var = this.d;
        if (kx6Var.b != null && kx6Var.a == null) {
            z = false;
        } else {
            z = true;
        }
        u4f.p(z);
        Uri uri = this.b;
        lx6 lx6Var = null;
        if (uri != null) {
            if (kx6Var.a != null) {
                lx6Var = new lx6(kx6Var);
            }
            ox6Var = new ox6(uri, null, lx6Var, null, this.e, null, this.f, this.g);
        } else {
            ox6Var = null;
        }
        String str = this.a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        hx6 hx6Var = this.c;
        hx6Var.getClass();
        ?? ix6Var = new ix6(hx6Var);
        mx6 mx6Var = this.h;
        mx6Var.getClass();
        return new tx6(str2, ix6Var, ox6Var, new nx6(mx6Var), by6.M, this.i);
    }
}
