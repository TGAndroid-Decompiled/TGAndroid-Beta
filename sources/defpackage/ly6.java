package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
public final class ly6 {
    public String a;
    public Uri b;
    public final my6 c = new my6();
    public final py6 d = new py6();
    public final List e = Collections.EMPTY_LIST;
    public final cu5 f;
    public final long g;
    public final ry6 h;
    public uy6 i;

    public ly6() {
        au5 au5Var = cu5.b;
        this.f = mh9.e;
        this.h = new ry6();
        this.i = uy6.d;
        this.g = -9223372036854775807L;
    }

    public final yy6 a() {
        boolean z;
        ty6 ty6Var;
        py6 py6Var = this.d;
        if (py6Var.b != null && py6Var.a == null) {
            z = false;
        } else {
            z = true;
        }
        p5f.p(z);
        Uri uri = this.b;
        qy6 qy6Var = null;
        if (uri != null) {
            if (py6Var.a != null) {
                qy6Var = new qy6(py6Var);
            }
            ty6Var = new ty6(uri, null, qy6Var, null, this.e, null, this.f, this.g);
        } else {
            ty6Var = null;
        }
        String str = this.a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        my6 my6Var = this.c;
        my6Var.getClass();
        ?? ny6Var = new ny6(my6Var);
        ry6 ry6Var = this.h;
        ry6Var.getClass();
        return new yy6(str2, ny6Var, ty6Var, new sy6(ry6Var), gz6.M, this.i);
    }
}
