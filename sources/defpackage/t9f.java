package defpackage;

import android.os.Build;
import android.view.View;
import j$.util.Objects;
public class t9f {
    public static final w9f b;
    public final w9f a;

    static {
        m9f i9fVar;
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            i9fVar = new l9f();
        } else if (i >= 30) {
            i9fVar = new k9f();
        } else if (i >= 29) {
            i9fVar = new j9f();
        } else {
            i9fVar = new i9f();
        }
        b = i9fVar.b().a.a().a.b().a.c();
    }

    public t9f(w9f w9fVar) {
        this.a = w9fVar;
    }

    public w9f a() {
        return this.a;
    }

    public w9f b() {
        return this.a;
    }

    public w9f c() {
        return this.a;
    }

    public sv3 e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t9f)) {
            return false;
        }
        t9f t9fVar = (t9f) obj;
        if (o() == t9fVar.o() && n() == t9fVar.n() && Objects.equals(k(), t9fVar.k()) && Objects.equals(i(), t9fVar.i()) && Objects.equals(e(), t9fVar.e())) {
            return true;
        }
        return false;
    }

    public t26 f(int i) {
        return t26.e;
    }

    public t26 g(int i) {
        if ((i & 8) == 0) {
            return t26.e;
        }
        po6.j("Unable to query the maximum insets for IME");
        return null;
    }

    public t26 h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), e());
    }

    public t26 i() {
        return t26.e;
    }

    public t26 j() {
        return k();
    }

    public t26 k() {
        return t26.e;
    }

    public t26 l() {
        return k();
    }

    public w9f m(int i, int i2, int i3, int i4) {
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

    public void q(t26[] t26VarArr) {
    }

    public void r(w9f w9fVar) {
    }

    public void s(t26 t26Var) {
    }

    public void t(int i) {
    }
}
