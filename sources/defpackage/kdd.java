package defpackage;

import android.os.Build;
import android.view.View;
import j$.util.Objects;
public class kdd {
    public static final ndd b;
    public final ndd a;

    static {
        ddd zcdVar;
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            zcdVar = new cdd();
        } else if (i >= 30) {
            zcdVar = new bdd();
        } else if (i >= 29) {
            zcdVar = new add();
        } else {
            zcdVar = new zcd();
        }
        b = zcdVar.b().a.a().a.b().a.c();
    }

    public kdd(ndd nddVar) {
        this.a = nddVar;
    }

    public ndd a() {
        return this.a;
    }

    public ndd b() {
        return this.a;
    }

    public ndd c() {
        return this.a;
    }

    public bs3 e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kdd)) {
            return false;
        }
        kdd kddVar = (kdd) obj;
        if (o() == kddVar.o() && n() == kddVar.n() && Objects.equals(k(), kddVar.k()) && Objects.equals(i(), kddVar.i()) && Objects.equals(e(), kddVar.e())) {
            return true;
        }
        return false;
    }

    public uw5 f(int i) {
        return uw5.e;
    }

    public uw5 g(int i) {
        if ((i & 8) == 0) {
            return uw5.e;
        }
        gi6.j("Unable to query the maximum insets for IME");
        return null;
    }

    public uw5 h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), e());
    }

    public uw5 i() {
        return uw5.e;
    }

    public uw5 j() {
        return k();
    }

    public uw5 k() {
        return uw5.e;
    }

    public uw5 l() {
        return k();
    }

    public ndd m(int i, int i2, int i3, int i4) {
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

    public void q(uw5[] uw5VarArr) {
    }

    public void r(ndd nddVar) {
    }

    public void s(uw5 uw5Var) {
    }

    public void t(int i) {
    }
}
