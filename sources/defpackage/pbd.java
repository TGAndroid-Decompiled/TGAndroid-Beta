package defpackage;

import android.os.Build;
import android.view.View;
import j$.util.Objects;
public class pbd {
    public static final sbd b;
    public final sbd a;

    static {
        ibd ebdVar;
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            ebdVar = new hbd();
        } else if (i >= 30) {
            ebdVar = new gbd();
        } else if (i >= 29) {
            ebdVar = new fbd();
        } else {
            ebdVar = new ebd();
        }
        b = ebdVar.b().a.a().a.b().a.c();
    }

    public pbd(sbd sbdVar) {
        this.a = sbdVar;
    }

    public sbd a() {
        return this.a;
    }

    public sbd b() {
        return this.a;
    }

    public sbd c() {
        return this.a;
    }

    public mr3 e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pbd)) {
            return false;
        }
        pbd pbdVar = (pbd) obj;
        if (o() == pbdVar.o() && n() == pbdVar.n() && Objects.equals(k(), pbdVar.k()) && Objects.equals(i(), pbdVar.i()) && Objects.equals(e(), pbdVar.e())) {
            return true;
        }
        return false;
    }

    public yv5 f(int i) {
        return yv5.e;
    }

    public yv5 g(int i) {
        if ((i & 8) == 0) {
            return yv5.e;
        }
        jh6.j("Unable to query the maximum insets for IME");
        return null;
    }

    public yv5 h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), e());
    }

    public yv5 i() {
        return yv5.e;
    }

    public yv5 j() {
        return k();
    }

    public yv5 k() {
        return yv5.e;
    }

    public yv5 l() {
        return k();
    }

    public sbd m(int i, int i2, int i3, int i4) {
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

    public void q(yv5[] yv5VarArr) {
    }

    public void r(sbd sbdVar) {
    }

    public void s(yv5 yv5Var) {
    }

    public void t(int i) {
    }
}
