package defpackage;

import android.os.Build;
import android.view.View;
import j$.util.Objects;
public class bdd {
    public static final edd b;
    public final edd a;

    static {
        ucd qcdVar;
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            qcdVar = new tcd();
        } else if (i >= 30) {
            qcdVar = new scd();
        } else if (i >= 29) {
            qcdVar = new rcd();
        } else {
            qcdVar = new qcd();
        }
        b = qcdVar.b().a.a().a.b().a.c();
    }

    public bdd(edd eddVar) {
        this.a = eddVar;
    }

    public edd a() {
        return this.a;
    }

    public edd b() {
        return this.a;
    }

    public edd c() {
        return this.a;
    }

    public zr3 e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bdd)) {
            return false;
        }
        bdd bddVar = (bdd) obj;
        if (o() == bddVar.o() && n() == bddVar.n() && Objects.equals(k(), bddVar.k()) && Objects.equals(i(), bddVar.i()) && Objects.equals(e(), bddVar.e())) {
            return true;
        }
        return false;
    }

    public sw5 f(int i) {
        return sw5.e;
    }

    public sw5 g(int i) {
        if ((i & 8) == 0) {
            return sw5.e;
        }
        ei6.j("Unable to query the maximum insets for IME");
        return null;
    }

    public sw5 h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), e());
    }

    public sw5 i() {
        return sw5.e;
    }

    public sw5 j() {
        return k();
    }

    public sw5 k() {
        return sw5.e;
    }

    public sw5 l() {
        return k();
    }

    public edd m(int i, int i2, int i3, int i4) {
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

    public void q(sw5[] sw5VarArr) {
    }

    public void r(edd eddVar) {
    }

    public void s(sw5 sw5Var) {
    }

    public void t(int i) {
    }
}
