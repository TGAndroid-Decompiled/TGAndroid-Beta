package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.util.WeakHashMap;
public final class b4g {
    public static final b4g b;
    public final y3g a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = x3g.s;
        } else if (i >= 30) {
            b = w3g.r;
        } else {
            b = y3g.b;
        }
    }

    public b4g(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            this.a = new x3g(this, windowInsets);
        } else if (i >= 30) {
            this.a = new w3g(this, windowInsets);
        } else if (i >= 29) {
            this.a = new v3g(this, windowInsets);
        } else if (i >= 28) {
            this.a = new u3g(this, windowInsets);
        } else {
            this.a = new t3g(this, windowInsets);
        }
    }

    public static ex5 e(ex5 ex5Var, int i, int i2, int i3, int i4) {
        int max = Math.max(0, ex5Var.a - i);
        int max2 = Math.max(0, ex5Var.b - i2);
        int max3 = Math.max(0, ex5Var.c - i3);
        int max4 = Math.max(0, ex5Var.d - i4);
        if (max == i && max2 == i2 && max3 == i3 && max4 == i4) {
            return ex5Var;
        }
        return ex5.b(max, max2, max3, max4);
    }

    public static b4g h(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        b4g b4gVar = new b4g(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = cif.a;
            b4g a = vhf.a(view);
            y3g y3gVar = b4gVar.a;
            y3gVar.r(a);
            y3gVar.d(view.getRootView());
            y3gVar.t(view.getWindowSystemUiVisibility());
        }
        return b4gVar;
    }

    public final int a() {
        return this.a.k().d;
    }

    public final int b() {
        return this.a.k().a;
    }

    public final int c() {
        return this.a.k().c;
    }

    public final int d() {
        return this.a.k().b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b4g)) {
            return false;
        }
        return Objects.equals(this.a, ((b4g) obj).a);
    }

    public final b4g f(int i, int i2, int i3, int i4) {
        r3g n3gVar;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 34) {
            n3gVar = new q3g(this);
        } else if (i5 >= 30) {
            n3gVar = new p3g(this);
        } else if (i5 >= 29) {
            n3gVar = new o3g(this);
        } else {
            n3gVar = new n3g(this);
        }
        n3gVar.h(ex5.b(i, i2, i3, i4));
        return n3gVar.b();
    }

    public final WindowInsets g() {
        y3g y3gVar = this.a;
        if (y3gVar instanceof s3g) {
            return ((s3g) y3gVar).c;
        }
        return null;
    }

    public final int hashCode() {
        y3g y3gVar = this.a;
        if (y3gVar == null) {
            return 0;
        }
        return y3gVar.hashCode();
    }

    public b4g() {
        this.a = new y3g(this);
    }
}
