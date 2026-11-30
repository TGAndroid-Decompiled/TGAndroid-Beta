package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.util.WeakHashMap;
public final class a7d {
    public static final a7d b;
    public final x6d a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = w6d.s;
        } else if (i >= 30) {
            b = v6d.r;
        } else {
            b = x6d.b;
        }
    }

    public a7d(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            this.a = new w6d(this, windowInsets);
        } else if (i >= 30) {
            this.a = new v6d(this, windowInsets);
        } else if (i >= 29) {
            this.a = new u6d(this, windowInsets);
        } else if (i >= 28) {
            this.a = new t6d(this, windowInsets);
        } else {
            this.a = new s6d(this, windowInsets);
        }
    }

    public static os5 e(os5 os5Var, int i, int i2, int i3, int i4) {
        int max = Math.max(0, os5Var.a - i);
        int max2 = Math.max(0, os5Var.b - i2);
        int max3 = Math.max(0, os5Var.c - i3);
        int max4 = Math.max(0, os5Var.d - i4);
        if (max == i && max2 == i2 && max3 == i3 && max4 == i4) {
            return os5Var;
        }
        return os5.b(max, max2, max3, max4);
    }

    public static a7d h(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        a7d a7dVar = new a7d(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = hlc.a;
            a7d a = alc.a(view);
            x6d x6dVar = a7dVar.a;
            x6dVar.r(a);
            x6dVar.d(view.getRootView());
            x6dVar.t(view.getWindowSystemUiVisibility());
        }
        return a7dVar;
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
        if (!(obj instanceof a7d)) {
            return false;
        }
        return Objects.equals(this.a, ((a7d) obj).a);
    }

    public final a7d f(int i, int i2, int i3, int i4) {
        q6d m6dVar;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 34) {
            m6dVar = new p6d(this);
        } else if (i5 >= 30) {
            m6dVar = new o6d(this);
        } else if (i5 >= 29) {
            m6dVar = new n6d(this);
        } else {
            m6dVar = new m6d(this);
        }
        m6dVar.g(os5.b(i, i2, i3, i4));
        return m6dVar.b();
    }

    public final WindowInsets g() {
        x6d x6dVar = this.a;
        if (x6dVar instanceof r6d) {
            return ((r6d) x6dVar).c;
        }
        return null;
    }

    public final int hashCode() {
        x6d x6dVar = this.a;
        if (x6dVar == null) {
            return 0;
        }
        return x6dVar.hashCode();
    }

    public a7d() {
        this.a = new x6d(this);
    }
}
