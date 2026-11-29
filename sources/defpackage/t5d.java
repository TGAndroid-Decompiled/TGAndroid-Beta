package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.util.WeakHashMap;
public final class t5d {
    public static final t5d b;
    public final q5d a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = p5d.s;
        } else if (i >= 30) {
            b = o5d.r;
        } else {
            b = q5d.b;
        }
    }

    public t5d(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            this.a = new p5d(this, windowInsets);
        } else if (i >= 30) {
            this.a = new o5d(this, windowInsets);
        } else if (i >= 29) {
            this.a = new n5d(this, windowInsets);
        } else if (i >= 28) {
            this.a = new m5d(this, windowInsets);
        } else {
            this.a = new l5d(this, windowInsets);
        }
    }

    public static gs5 e(gs5 gs5Var, int i, int i2, int i3, int i4) {
        int max = Math.max(0, gs5Var.a - i);
        int max2 = Math.max(0, gs5Var.b - i2);
        int max3 = Math.max(0, gs5Var.c - i3);
        int max4 = Math.max(0, gs5Var.d - i4);
        if (max == i && max2 == i2 && max3 == i3 && max4 == i4) {
            return gs5Var;
        }
        return gs5.b(max, max2, max3, max4);
    }

    public static t5d h(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        t5d t5dVar = new t5d(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = lkc.a;
            t5d a = ekc.a(view);
            q5d q5dVar = t5dVar.a;
            q5dVar.r(a);
            q5dVar.d(view.getRootView());
            q5dVar.t(view.getWindowSystemUiVisibility());
        }
        return t5dVar;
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
        if (!(obj instanceof t5d)) {
            return false;
        }
        return Objects.equals(this.a, ((t5d) obj).a);
    }

    public final t5d f(int i, int i2, int i3, int i4) {
        j5d f5dVar;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 34) {
            f5dVar = new i5d(this);
        } else if (i5 >= 30) {
            f5dVar = new h5d(this);
        } else if (i5 >= 29) {
            f5dVar = new g5d(this);
        } else {
            f5dVar = new f5d(this);
        }
        f5dVar.g(gs5.b(i, i2, i3, i4));
        return f5dVar.b();
    }

    public final WindowInsets g() {
        q5d q5dVar = this.a;
        if (q5dVar instanceof k5d) {
            return ((k5d) q5dVar).c;
        }
        return null;
    }

    public final int hashCode() {
        q5d q5dVar = this.a;
        if (q5dVar == null) {
            return 0;
        }
        return q5dVar.hashCode();
    }

    public t5d() {
        this.a = new q5d(this);
    }
}
