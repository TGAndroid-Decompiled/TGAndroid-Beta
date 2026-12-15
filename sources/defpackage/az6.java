package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
public final class az6 {
    public String a;
    public Uri b;
    public final bz6 c = new bz6();
    public final ez6 d = new ez6();
    public final List e = Collections.EMPTY_LIST;
    public final bv5 f;
    public final long g;
    public final gz6 h;
    public jz6 i;

    public az6() {
        zu5 zu5Var = bv5.b;
        this.f = li9.e;
        this.h = new gz6();
        this.i = jz6.d;
        this.g = -9223372036854775807L;
    }

    public final nz6 a() {
        boolean z;
        iz6 iz6Var;
        ez6 ez6Var = this.d;
        if (ez6Var.b != null && ez6Var.a == null) {
            z = false;
        } else {
            z = true;
        }
        o7f.p(z);
        Uri uri = this.b;
        fz6 fz6Var = null;
        if (uri != null) {
            if (ez6Var.a != null) {
                fz6Var = new fz6(ez6Var);
            }
            iz6Var = new iz6(uri, null, fz6Var, null, this.e, null, this.f, this.g);
        } else {
            iz6Var = null;
        }
        String str = this.a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        bz6 bz6Var = this.c;
        bz6Var.getClass();
        ?? cz6Var = new cz6(bz6Var);
        gz6 gz6Var = this.h;
        gz6Var.getClass();
        return new nz6(str2, cz6Var, iz6Var, new hz6(gz6Var), vz6.M, this.i);
    }
}
