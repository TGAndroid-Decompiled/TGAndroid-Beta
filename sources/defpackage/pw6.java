package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
public final class pw6 {
    public String a;
    public Uri b;
    public final qw6 c = new qw6();
    public final tw6 d = new tw6();
    public final List e = Collections.EMPTY_LIST;
    public final js5 f;
    public final long g;
    public final vw6 h;
    public yw6 i;

    public pw6() {
        hs5 hs5Var = js5.b;
        this.f = te9.e;
        this.h = new vw6();
        this.i = yw6.d;
        this.g = -9223372036854775807L;
    }

    public final cx6 a() {
        boolean z;
        xw6 xw6Var;
        tw6 tw6Var = this.d;
        if (tw6Var.b != null && tw6Var.a == null) {
            z = false;
        } else {
            z = true;
        }
        w2f.p(z);
        Uri uri = this.b;
        uw6 uw6Var = null;
        if (uri != null) {
            if (tw6Var.a != null) {
                uw6Var = new uw6(tw6Var);
            }
            xw6Var = new xw6(uri, null, uw6Var, null, this.e, null, this.f, this.g);
        } else {
            xw6Var = null;
        }
        String str = this.a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        qw6 qw6Var = this.c;
        qw6Var.getClass();
        ?? rw6Var = new rw6(qw6Var);
        vw6 vw6Var = this.h;
        vw6Var.getClass();
        return new cx6(str2, rw6Var, xw6Var, new ww6(vw6Var), kx6.M, this.i);
    }
}
