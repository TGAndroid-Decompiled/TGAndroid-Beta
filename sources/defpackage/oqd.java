package defpackage;

import android.os.Build;
import android.view.View;
import j$.util.Objects;
public class oqd {
    public static final rqd b;
    public final rqd a;

    static {
        hqd dqdVar;
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            dqdVar = new gqd();
        } else if (i >= 30) {
            dqdVar = new fqd();
        } else if (i >= 29) {
            dqdVar = new eqd();
        } else {
            dqdVar = new dqd();
        }
        b = dqdVar.b().a.a().a.b().a.c();
    }

    public oqd(rqd rqdVar) {
        this.a = rqdVar;
    }

    public rqd a() {
        return this.a;
    }

    public rqd b() {
        return this.a;
    }

    public rqd c() {
        return this.a;
    }

    public yv3 e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oqd)) {
            return false;
        }
        oqd oqdVar = (oqd) obj;
        if (o() == oqdVar.o() && n() == oqdVar.n() && Objects.equals(k(), oqdVar.k()) && Objects.equals(i(), oqdVar.i()) && Objects.equals(e(), oqdVar.e())) {
            return true;
        }
        return false;
    }

    public b36 f(int i) {
        return b36.e;
    }

    public b36 g(int i) {
        if ((i & 8) == 0) {
            return b36.e;
        }
        wo6.j("Unable to query the maximum insets for IME");
        return null;
    }

    public b36 h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), e());
    }

    public b36 i() {
        return b36.e;
    }

    public b36 j() {
        return k();
    }

    public b36 k() {
        return b36.e;
    }

    public b36 l() {
        return k();
    }

    public rqd m(int i, int i2, int i3, int i4) {
        return b;
    }

    public boolean n() {
        return false;
    }

    public boolean o() {
        return false;
    }

    public boolean p(int i) {
        return true;
    }

    public void d(View view) {
    }

    public void q(b36[] b36VarArr) {
    }

    public void r(rqd rqdVar) {
    }

    public void s(b36 b36Var) {
    }

    public void t(int i) {
    }
}
