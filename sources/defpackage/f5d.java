package defpackage;

import android.os.Build;
import android.view.View;
import j$.util.Objects;
public class f5d {
    public static final i5d b;
    public final i5d a;

    static {
        y4d u4dVar;
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            u4dVar = new x4d();
        } else if (i >= 30) {
            u4dVar = new w4d();
        } else if (i >= 29) {
            u4dVar = new v4d();
        } else {
            u4dVar = new u4d();
        }
        b = u4dVar.b().a.a().a.b().a.c();
    }

    public f5d(i5d i5dVar) {
        this.a = i5dVar;
    }

    public i5d a() {
        return this.a;
    }

    public i5d b() {
        return this.a;
    }

    public i5d c() {
        return this.a;
    }

    public mp3 e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f5d)) {
            return false;
        }
        f5d f5dVar = (f5d) obj;
        if (o() == f5dVar.o() && n() == f5dVar.n() && Objects.equals(k(), f5dVar.k()) && Objects.equals(i(), f5dVar.i()) && Objects.equals(e(), f5dVar.e())) {
            return true;
        }
        return false;
    }

    public lr5 f(int i) {
        return lr5.e;
    }

    public lr5 g(int i) {
        if ((i & 8) == 0) {
            return lr5.e;
        }
        kr5.i("Unable to query the maximum insets for IME");
        return null;
    }

    public lr5 h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), e());
    }

    public lr5 i() {
        return lr5.e;
    }

    public lr5 j() {
        return k();
    }

    public lr5 k() {
        return lr5.e;
    }

    public lr5 l() {
        return k();
    }

    public i5d m(int i, int i2, int i3, int i4) {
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

    public void q(lr5[] lr5VarArr) {
    }

    public void r(i5d i5dVar) {
    }

    public void s(lr5 lr5Var) {
    }

    public void t(int i) {
    }
}
