package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
public final class uy6 {
    public String a;
    public Uri b;
    public final vy6 c = new vy6();
    public final yy6 d = new yy6();
    public final List e = Collections.EMPTY_LIST;
    public final wu5 f;
    public final long g;
    public final az6 h;
    public dz6 i;

    public uy6() {
        uu5 uu5Var = wu5.b;
        this.f = fi9.e;
        this.h = new az6();
        this.i = dz6.d;
        this.g = -9223372036854775807L;
    }

    public final hz6 a() {
        boolean z;
        cz6 cz6Var;
        yy6 yy6Var = this.d;
        if (yy6Var.b != null && yy6Var.a == null) {
            z = false;
        } else {
            z = true;
        }
        a7f.p(z);
        Uri uri = this.b;
        zy6 zy6Var = null;
        if (uri != null) {
            if (yy6Var.a != null) {
                zy6Var = new zy6(yy6Var);
            }
            cz6Var = new cz6(uri, null, zy6Var, null, this.e, null, this.f, this.g);
        } else {
            cz6Var = null;
        }
        String str = this.a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        vy6 vy6Var = this.c;
        vy6Var.getClass();
        ?? wy6Var = new wy6(vy6Var);
        az6 az6Var = this.h;
        az6Var.getClass();
        return new hz6(str2, wy6Var, cz6Var, new bz6(az6Var), pz6.M, this.i);
    }
}
