package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.util.WeakHashMap;
public final class f8d {
    public static final f8d b;
    public final c8d a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = b8d.s;
        } else if (i >= 30) {
            b = a8d.r;
        } else {
            b = c8d.b;
        }
    }

    public f8d(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            this.a = new b8d(this, windowInsets);
        } else if (i >= 30) {
            this.a = new a8d(this, windowInsets);
        } else if (i >= 29) {
            this.a = new z7d(this, windowInsets);
        } else if (i >= 28) {
            this.a = new y7d(this, windowInsets);
        } else {
            this.a = new x7d(this, windowInsets);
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

    public static f8d h(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        f8d f8dVar = new f8d(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = pmc.a;
            f8d a = imc.a(view);
            c8d c8dVar = f8dVar.a;
            c8dVar.r(a);
            c8dVar.d(view.getRootView());
            c8dVar.t(view.getWindowSystemUiVisibility());
        }
        return f8dVar;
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
        if (!(obj instanceof f8d)) {
            return false;
        }
        return Objects.equals(this.a, ((f8d) obj).a);
    }

    public final f8d f(int i, int i2, int i3, int i4) {
        v7d r7dVar;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 34) {
            r7dVar = new u7d(this);
        } else if (i5 >= 30) {
            r7dVar = new t7d(this);
        } else if (i5 >= 29) {
            r7dVar = new s7d(this);
        } else {
            r7dVar = new r7d(this);
        }
        r7dVar.g(kt5.b(i, i2, i3, i4));
        return r7dVar.b();
    }

    public final WindowInsets g() {
        c8d c8dVar = this.a;
        if (c8dVar instanceof w7d) {
            return ((w7d) c8dVar).c;
        }
        return null;
    }

    public final int hashCode() {
        c8d c8dVar = this.a;
        if (c8dVar == null) {
            return 0;
        }
        return c8dVar.hashCode();
    }

    public f8d() {
        this.a = new c8d(this);
    }
}
