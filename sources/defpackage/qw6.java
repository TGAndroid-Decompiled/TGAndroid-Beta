package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
public final class qw6 {
    public String a;
    public Uri b;
    public final rw6 c = new rw6();
    public final uw6 d = new uw6();
    public final List e = Collections.EMPTY_LIST;
    public final ks5 f;
    public final long g;
    public final ww6 h;
    public zw6 i;

    public qw6() {
        is5 is5Var = ks5.b;
        this.f = te9.e;
        this.h = new ww6();
        this.i = zw6.d;
        this.g = -9223372036854775807L;
    }

    public final dx6 a() {
        boolean z;
        yw6 yw6Var;
        uw6 uw6Var = this.d;
        if (uw6Var.b != null && uw6Var.a == null) {
            z = false;
        } else {
            z = true;
        }
        v2f.p(z);
        Uri uri = this.b;
        vw6 vw6Var = null;
        if (uri != null) {
            if (uw6Var.a != null) {
                vw6Var = new vw6(uw6Var);
            }
            yw6Var = new yw6(uri, null, vw6Var, null, this.e, null, this.f, this.g);
        } else {
            yw6Var = null;
        }
        String str = this.a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        rw6 rw6Var = this.c;
        rw6Var.getClass();
        ?? sw6Var = new sw6(rw6Var);
        ww6 ww6Var = this.h;
        ww6Var.getClass();
        return new dx6(str2, sw6Var, yw6Var, new xw6(ww6Var), lx6.M, this.i);
    }
}
