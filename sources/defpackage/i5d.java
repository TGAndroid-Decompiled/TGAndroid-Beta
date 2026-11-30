package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.util.WeakHashMap;
public final class i5d {
    public static final i5d b;
    public final f5d a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = e5d.s;
        } else if (i >= 30) {
            b = d5d.r;
        } else {
            b = f5d.b;
        }
    }

    public i5d(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            this.a = new e5d(this, windowInsets);
        } else if (i >= 30) {
            this.a = new d5d(this, windowInsets);
        } else if (i >= 29) {
            this.a = new c5d(this, windowInsets);
        } else if (i >= 28) {
            this.a = new b5d(this, windowInsets);
        } else {
            this.a = new a5d(this, windowInsets);
        }
    }

    public static lr5 e(lr5 lr5Var, int i, int i2, int i3, int i4) {
        int max = Math.max(0, lr5Var.a - i);
        int max2 = Math.max(0, lr5Var.b - i2);
        int max3 = Math.max(0, lr5Var.c - i3);
        int max4 = Math.max(0, lr5Var.d - i4);
        if (max == i && max2 == i2 && max3 == i3 && max4 == i4) {
            return lr5Var;
        }
        return lr5.b(max, max2, max3, max4);
    }

    public static i5d h(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        i5d i5dVar = new i5d(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = zjc.a;
            i5d a = sjc.a(view);
            f5d f5dVar = i5dVar.a;
            f5dVar.r(a);
            f5dVar.d(view.getRootView());
            f5dVar.t(view.getWindowSystemUiVisibility());
        }
        return i5dVar;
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
        if (!(obj instanceof i5d)) {
            return false;
        }
        return Objects.equals(this.a, ((i5d) obj).a);
    }

    public final i5d f(int i, int i2, int i3, int i4) {
        y4d u4dVar;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 34) {
            u4dVar = new x4d(this);
        } else if (i5 >= 30) {
            u4dVar = new w4d(this);
        } else if (i5 >= 29) {
            u4dVar = new v4d(this);
        } else {
            u4dVar = new u4d(this);
        }
        u4dVar.g(lr5.b(i, i2, i3, i4));
        return u4dVar.b();
    }

    public final WindowInsets g() {
        f5d f5dVar = this.a;
        if (f5dVar instanceof z4d) {
            return ((z4d) f5dVar).c;
        }
        return null;
    }

    public final int hashCode() {
        f5d f5dVar = this.a;
        if (f5dVar == null) {
            return 0;
        }
        return f5dVar.hashCode();
    }

    public i5d() {
        this.a = new f5d(this);
    }
}
