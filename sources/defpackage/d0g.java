package defpackage;

import android.os.Build;
import android.view.View;
import j$.util.Objects;
public class d0g {
    public static final g0g b;
    public final g0g a;

    static {
        wzf szfVar;
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            szfVar = new vzf();
        } else if (i >= 30) {
            szfVar = new uzf();
        } else if (i >= 29) {
            szfVar = new tzf();
        } else {
            szfVar = new szf();
        }
        b = szfVar.b().a.a().a.b().a.c();
    }

    public d0g(g0g g0gVar) {
        this.a = g0gVar;
    }

    public g0g a() {
        return this.a;
    }

    public g0g b() {
        return this.a;
    }

    public g0g c() {
        return this.a;
    }

    public rs3 e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0g)) {
            return false;
        }
        d0g d0gVar = (d0g) obj;
        if (o() == d0gVar.o() && n() == d0gVar.n() && Objects.equals(k(), d0gVar.k()) && Objects.equals(i(), d0gVar.i()) && Objects.equals(e(), d0gVar.e())) {
            return true;
        }
        return false;
    }

    public dx5 f(int i) {
        return dx5.e;
    }

    public dx5 g(int i) {
        if ((i & 8) == 0) {
            return dx5.e;
        }
        ji6.l("Unable to query the maximum insets for IME");
        return null;
    }

    public dx5 h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), e());
    }

    public dx5 i() {
        return dx5.e;
    }

    public dx5 j() {
        return k();
    }

    public dx5 k() {
        return dx5.e;
    }

    public dx5 l() {
        return k();
    }

    public g0g m(int i, int i2, int i3, int i4) {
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

    public void q(dx5[] dx5VarArr) {
    }

    public void r(g0g g0gVar) {
    }

    public void s(dx5 dx5Var) {
    }

    public void t(int i) {
    }
}
