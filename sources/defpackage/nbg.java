package defpackage;

import android.os.Build;
import android.view.View;
import j$.util.Objects;
public class nbg {
    public static final qbg b;
    public final qbg a;

    static {
        gbg cbgVar;
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            cbgVar = new fbg();
        } else if (i >= 30) {
            cbgVar = new ebg();
        } else if (i >= 29) {
            cbgVar = new dbg();
        } else {
            cbgVar = new cbg();
        }
        b = cbgVar.b().a.a().a.b().a.c();
    }

    public nbg(qbg qbgVar) {
        this.a = qbgVar;
    }

    public qbg a() {
        return this.a;
    }

    public qbg b() {
        return this.a;
    }

    public qbg c() {
        return this.a;
    }

    public cr3 e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nbg)) {
            return false;
        }
        nbg nbgVar = (nbg) obj;
        if (o() == nbgVar.o() && n() == nbgVar.n() && Objects.equals(k(), nbgVar.k()) && Objects.equals(i(), nbgVar.i()) && Objects.equals(e(), nbgVar.e())) {
            return true;
        }
        return false;
    }

    public ut5 f(int i) {
        return ut5.e;
    }

    public ut5 g(int i) {
        if ((i & 8) == 0) {
            return ut5.e;
        }
        qf6.j("Unable to query the maximum insets for IME");
        return null;
    }

    public ut5 h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), e());
    }

    public ut5 i() {
        return ut5.e;
    }

    public ut5 j() {
        return k();
    }

    public ut5 k() {
        return ut5.e;
    }

    public ut5 l() {
        return k();
    }

    public qbg m(int i, int i2, int i3, int i4) {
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

    public void q(ut5[] ut5VarArr) {
    }

    public void r(qbg qbgVar) {
    }

    public void s(ut5 ut5Var) {
    }

    public void t(int i) {
    }
}
