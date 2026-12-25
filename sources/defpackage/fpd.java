package defpackage;

import android.os.Build;
import android.view.View;
import j$.util.Objects;
public class fpd {
    public static final ipd b;
    public final ipd a;

    static {
        yod uodVar;
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            uodVar = new xod();
        } else if (i >= 30) {
            uodVar = new wod();
        } else if (i >= 29) {
            uodVar = new vod();
        } else {
            uodVar = new uod();
        }
        b = uodVar.b().a.a().a.b().a.c();
    }

    public fpd(ipd ipdVar) {
        this.a = ipdVar;
    }

    public ipd a() {
        return this.a;
    }

    public ipd b() {
        return this.a;
    }

    public ipd c() {
        return this.a;
    }

    public wv3 e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fpd)) {
            return false;
        }
        fpd fpdVar = (fpd) obj;
        if (o() == fpdVar.o() && n() == fpdVar.n() && Objects.equals(k(), fpdVar.k()) && Objects.equals(i(), fpdVar.i()) && Objects.equals(e(), fpdVar.e())) {
            return true;
        }
        return false;
    }

    public x26 f(int i) {
        return x26.e;
    }

    public x26 g(int i) {
        if ((i & 8) == 0) {
            return x26.e;
        }
        to6.k("Unable to query the maximum insets for IME");
        return null;
    }

    public x26 h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), e());
    }

    public x26 i() {
        return x26.e;
    }

    public x26 j() {
        return k();
    }

    public x26 k() {
        return x26.e;
    }

    public x26 l() {
        return k();
    }

    public ipd m(int i, int i2, int i3, int i4) {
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

    public void q(x26[] x26VarArr) {
    }

    public void r(ipd ipdVar) {
    }

    public void s(x26 x26Var) {
    }

    public void t(int i) {
    }
}
