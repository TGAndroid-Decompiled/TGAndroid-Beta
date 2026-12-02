package defpackage;

import android.os.Build;
import android.view.View;
import j$.util.Objects;
public class b9d {
    public static final e9d b;
    public final e9d a;

    static {
        u8d q8dVar;
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            q8dVar = new t8d();
        } else if (i >= 30) {
            q8dVar = new s8d();
        } else if (i >= 29) {
            q8dVar = new r8d();
        } else {
            q8dVar = new q8d();
        }
        b = q8dVar.b().a.a().a.b().a.c();
    }

    public b9d(e9d e9dVar) {
        this.a = e9dVar;
    }

    public e9d a() {
        return this.a;
    }

    public e9d b() {
        return this.a;
    }

    public e9d c() {
        return this.a;
    }

    public dr3 e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b9d)) {
            return false;
        }
        b9d b9dVar = (b9d) obj;
        if (o() == b9dVar.o() && n() == b9dVar.n() && Objects.equals(k(), b9dVar.k()) && Objects.equals(i(), b9dVar.i()) && Objects.equals(e(), b9dVar.e())) {
            return true;
        }
        return false;
    }

    public fu5 f(int i) {
        return fu5.e;
    }

    public fu5 g(int i) {
        if ((i & 8) == 0) {
            return fu5.e;
        }
        of6.i("Unable to query the maximum insets for IME");
        return null;
    }

    public fu5 h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), e());
    }

    public fu5 i() {
        return fu5.e;
    }

    public fu5 j() {
        return k();
    }

    public fu5 k() {
        return fu5.e;
    }

    public fu5 l() {
        return k();
    }

    public e9d m(int i, int i2, int i3, int i4) {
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

    public void q(fu5[] fu5VarArr) {
    }

    public void r(e9d e9dVar) {
    }

    public void s(fu5 fu5Var) {
    }

    public void t(int i) {
    }
}
