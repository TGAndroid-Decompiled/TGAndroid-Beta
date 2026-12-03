package defpackage;

import android.os.Build;
import android.view.View;
import j$.util.Objects;
public class a9d {
    public static final d9d b;
    public final d9d a;

    static {
        t8d p8dVar;
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            p8dVar = new s8d();
        } else if (i >= 30) {
            p8dVar = new r8d();
        } else if (i >= 29) {
            p8dVar = new q8d();
        } else {
            p8dVar = new p8d();
        }
        b = p8dVar.b().a.a().a.b().a.c();
    }

    public a9d(d9d d9dVar) {
        this.a = d9dVar;
    }

    public d9d a() {
        return this.a;
    }

    public d9d b() {
        return this.a;
    }

    public d9d c() {
        return this.a;
    }

    public er3 e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a9d)) {
            return false;
        }
        a9d a9dVar = (a9d) obj;
        if (o() == a9dVar.o() && n() == a9dVar.n() && Objects.equals(k(), a9dVar.k()) && Objects.equals(i(), a9dVar.i()) && Objects.equals(e(), a9dVar.e())) {
            return true;
        }
        return false;
    }

    public gu5 f(int i) {
        return gu5.e;
    }

    public gu5 g(int i) {
        if ((i & 8) == 0) {
            return gu5.e;
        }
        pf6.i("Unable to query the maximum insets for IME");
        return null;
    }

    public gu5 h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), e());
    }

    public gu5 i() {
        return gu5.e;
    }

    public gu5 j() {
        return k();
    }

    public gu5 k() {
        return gu5.e;
    }

    public gu5 l() {
        return k();
    }

    public d9d m(int i, int i2, int i3, int i4) {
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

    public void q(gu5[] gu5VarArr) {
    }

    public void r(d9d d9dVar) {
    }

    public void s(gu5 gu5Var) {
    }

    public void t(int i) {
    }
}
