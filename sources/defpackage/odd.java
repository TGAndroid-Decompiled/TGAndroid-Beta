package defpackage;

import android.os.Build;
import android.view.View;
import j$.util.Objects;
public class odd {
    public static final rdd b;
    public final rdd a;

    static {
        hdd dddVar;
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            dddVar = new gdd();
        } else if (i >= 30) {
            dddVar = new fdd();
        } else if (i >= 29) {
            dddVar = new edd();
        } else {
            dddVar = new ddd();
        }
        b = dddVar.b().a.a().a.b().a.c();
    }

    public odd(rdd rddVar) {
        this.a = rddVar;
    }

    public rdd a() {
        return this.a;
    }

    public rdd b() {
        return this.a;
    }

    public rdd c() {
        return this.a;
    }

    public cs3 e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof odd)) {
            return false;
        }
        odd oddVar = (odd) obj;
        if (o() == oddVar.o() && n() == oddVar.n() && Objects.equals(k(), oddVar.k()) && Objects.equals(i(), oddVar.i()) && Objects.equals(e(), oddVar.e())) {
            return true;
        }
        return false;
    }

    public xw5 f(int i) {
        return xw5.e;
    }

    public xw5 g(int i) {
        if ((i & 8) == 0) {
            return xw5.e;
        }
        ji6.j("Unable to query the maximum insets for IME");
        return null;
    }

    public xw5 h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), e());
    }

    public xw5 i() {
        return xw5.e;
    }

    public xw5 j() {
        return k();
    }

    public xw5 k() {
        return xw5.e;
    }

    public xw5 l() {
        return k();
    }

    public rdd m(int i, int i2, int i3, int i4) {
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

    public void q(xw5[] xw5VarArr) {
    }

    public void r(rdd rddVar) {
    }

    public void s(xw5 xw5Var) {
    }

    public void t(int i) {
    }
}
