package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
public final class ow6 {
    public String a;
    public Uri b;
    public final pw6 c = new pw6();
    public final sw6 d = new sw6();
    public final List e = Collections.EMPTY_LIST;
    public final is5 f;
    public final long g;
    public final uw6 h;
    public xw6 i;

    public ow6() {
        gs5 gs5Var = is5.b;
        this.f = se9.e;
        this.h = new uw6();
        this.i = xw6.d;
        this.g = -9223372036854775807L;
    }

    public final bx6 a() {
        boolean z;
        ww6 ww6Var;
        sw6 sw6Var = this.d;
        if (sw6Var.b != null && sw6Var.a == null) {
            z = false;
        } else {
            z = true;
        }
        v2f.p(z);
        Uri uri = this.b;
        tw6 tw6Var = null;
        if (uri != null) {
            if (sw6Var.a != null) {
                tw6Var = new tw6(sw6Var);
            }
            ww6Var = new ww6(uri, null, tw6Var, null, this.e, null, this.f, this.g);
        } else {
            ww6Var = null;
        }
        String str = this.a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        pw6 pw6Var = this.c;
        pw6Var.getClass();
        ?? qw6Var = new qw6(pw6Var);
        uw6 uw6Var = this.h;
        uw6Var.getClass();
        return new bx6(str2, qw6Var, ww6Var, new vw6(uw6Var), jx6.M, this.i);
    }
}
