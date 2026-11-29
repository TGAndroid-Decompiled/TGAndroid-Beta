package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
public final class qu6 {
    public String a;
    public Uri b;
    public final ru6 c = new ru6();
    public final uu6 d = new uu6();
    public final List e = Collections.EMPTY_LIST;
    public final kq5 f;
    public final long g;
    public final wu6 h;
    public zu6 i;

    public qu6() {
        iq5 iq5Var = kq5.b;
        this.f = bc9.e;
        this.h = new wu6();
        this.i = zu6.d;
        this.g = -9223372036854775807L;
    }

    public final dv6 a() {
        boolean z;
        yu6 yu6Var;
        uu6 uu6Var = this.d;
        if (uu6Var.b != null && uu6Var.a == null) {
            z = false;
        } else {
            z = true;
        }
        kze.p(z);
        Uri uri = this.b;
        vu6 vu6Var = null;
        if (uri != null) {
            if (uu6Var.a != null) {
                vu6Var = new vu6(uu6Var);
            }
            yu6Var = new yu6(uri, null, vu6Var, null, this.e, null, this.f, this.g);
        } else {
            yu6Var = null;
        }
        String str = this.a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        ru6 ru6Var = this.c;
        ru6Var.getClass();
        ?? su6Var = new su6(ru6Var);
        wu6 wu6Var = this.h;
        wu6Var.getClass();
        return new dv6(str2, su6Var, yu6Var, new xu6(wu6Var), lv6.M, this.i);
    }
}
