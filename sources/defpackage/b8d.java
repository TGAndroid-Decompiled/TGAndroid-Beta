package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.util.WeakHashMap;
public final class b8d {
    public static final b8d b;
    public final y7d a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = x7d.s;
        } else if (i >= 30) {
            b = w7d.r;
        } else {
            b = y7d.b;
        }
    }

    public b8d(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            this.a = new x7d(this, windowInsets);
        } else if (i >= 30) {
            this.a = new w7d(this, windowInsets);
        } else if (i >= 29) {
            this.a = new v7d(this, windowInsets);
        } else if (i >= 28) {
            this.a = new u7d(this, windowInsets);
        } else {
            this.a = new t7d(this, windowInsets);
        }
    }

    public static kt5 e(kt5 kt5Var, int i, int i2, int i3, int i4) {
        int max = Math.max(0, kt5Var.a - i);
        int max2 = Math.max(0, kt5Var.b - i2);
        int max3 = Math.max(0, kt5Var.c - i3);
        int max4 = Math.max(0, kt5Var.d - i4);
        if (max == i && max2 == i2 && max3 == i3 && max4 == i4) {
            return kt5Var;
        }
        return kt5.b(max, max2, max3, max4);
    }

    public static b8d h(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        b8d b8dVar = new b8d(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = imc.a;
            b8d a = bmc.a(view);
            y7d y7dVar = b8dVar.a;
            y7dVar.r(a);
            y7dVar.d(view.getRootView());
            y7dVar.t(view.getWindowSystemUiVisibility());
        }
        return b8dVar;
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
        if (!(obj instanceof b8d)) {
            return false;
        }
        return Objects.equals(this.a, ((b8d) obj).a);
    }

    public final b8d f(int i, int i2, int i3, int i4) {
        r7d n7dVar;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 34) {
            n7dVar = new q7d(this);
        } else if (i5 >= 30) {
            n7dVar = new p7d(this);
        } else if (i5 >= 29) {
            n7dVar = new o7d(this);
        } else {
            n7dVar = new n7d(this);
        }
        n7dVar.g(kt5.b(i, i2, i3, i4));
        return n7dVar.b();
    }

    public final WindowInsets g() {
        y7d y7dVar = this.a;
        if (y7dVar instanceof s7d) {
            return ((s7d) y7dVar).c;
        }
        return null;
    }

    public final int hashCode() {
        y7d y7dVar = this.a;
        if (y7dVar == null) {
            return 0;
        }
        return y7dVar.hashCode();
    }

    public b8d() {
        this.a = new y7d(this);
    }
}
