package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.util.WeakHashMap;
public final class e9d {
    public static final e9d b;
    public final b9d a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = a9d.s;
        } else if (i >= 30) {
            b = z8d.r;
        } else {
            b = b9d.b;
        }
    }

    public e9d(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            this.a = new a9d(this, windowInsets);
        } else if (i >= 30) {
            this.a = new z8d(this, windowInsets);
        } else if (i >= 29) {
            this.a = new y8d(this, windowInsets);
        } else if (i >= 28) {
            this.a = new x8d(this, windowInsets);
        } else {
            this.a = new w8d(this, windowInsets);
        }
    }

    public static fu5 e(fu5 fu5Var, int i, int i2, int i3, int i4) {
        int max = Math.max(0, fu5Var.a - i);
        int max2 = Math.max(0, fu5Var.b - i2);
        int max3 = Math.max(0, fu5Var.c - i3);
        int max4 = Math.max(0, fu5Var.d - i4);
        if (max == i && max2 == i2 && max3 == i3 && max4 == i4) {
            return fu5Var;
        }
        return fu5.b(max, max2, max3, max4);
    }

    public static e9d h(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        e9d e9dVar = new e9d(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = knc.a;
            e9d a = dnc.a(view);
            b9d b9dVar = e9dVar.a;
            b9dVar.r(a);
            b9dVar.d(view.getRootView());
            b9dVar.t(view.getWindowSystemUiVisibility());
        }
        return e9dVar;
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
        if (!(obj instanceof e9d)) {
            return false;
        }
        return Objects.equals(this.a, ((e9d) obj).a);
    }

    public final e9d f(int i, int i2, int i3, int i4) {
        u8d q8dVar;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 34) {
            q8dVar = new t8d(this);
        } else if (i5 >= 30) {
            q8dVar = new s8d(this);
        } else if (i5 >= 29) {
            q8dVar = new r8d(this);
        } else {
            q8dVar = new q8d(this);
        }
        q8dVar.g(fu5.b(i, i2, i3, i4));
        return q8dVar.b();
    }

    public final WindowInsets g() {
        b9d b9dVar = this.a;
        if (b9dVar instanceof v8d) {
            return ((v8d) b9dVar).c;
        }
        return null;
    }

    public final int hashCode() {
        b9d b9dVar = this.a;
        if (b9dVar == null) {
            return 0;
        }
        return b9dVar.hashCode();
    }

    public e9d() {
        this.a = new b9d(this);
    }
}
