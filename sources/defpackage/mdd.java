package defpackage;

import android.os.Build;
import android.view.View;
import j$.util.Objects;
public class mdd {
    public static final pdd b;
    public final pdd a;

    static {
        fdd bddVar;
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            bddVar = new edd();
        } else if (i >= 30) {
            bddVar = new ddd();
        } else if (i >= 29) {
            bddVar = new cdd();
        } else {
            bddVar = new bdd();
        }
        b = bddVar.b().a.a().a.b().a.c();
    }

    public mdd(pdd pddVar) {
        this.a = pddVar;
    }

    public pdd a() {
        return this.a;
    }

    public pdd b() {
        return this.a;
    }

    public pdd c() {
        return this.a;
    }

    public cs3 e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mdd)) {
            return false;
        }
        mdd mddVar = (mdd) obj;
        if (o() == mddVar.o() && n() == mddVar.n() && Objects.equals(k(), mddVar.k()) && Objects.equals(i(), mddVar.i()) && Objects.equals(e(), mddVar.e())) {
            return true;
        }
        return false;
    }

    public vw5 f(int i) {
        return vw5.e;
    }

    public vw5 g(int i) {
        if ((i & 8) == 0) {
            return vw5.e;
        }
        hi6.j("Unable to query the maximum insets for IME");
        return null;
    }

    public vw5 h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), e());
    }

    public vw5 i() {
        return vw5.e;
    }

    public vw5 j() {
        return k();
    }

    public vw5 k() {
        return vw5.e;
    }

    public vw5 l() {
        return k();
    }

    public pdd m(int i, int i2, int i3, int i4) {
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

    public void q(vw5[] vw5VarArr) {
    }

    public void r(pdd pddVar) {
    }

    public void s(vw5 vw5Var) {
    }

    public void t(int i) {
    }
}
