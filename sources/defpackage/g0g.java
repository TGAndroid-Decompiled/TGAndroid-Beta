package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.util.WeakHashMap;
public final class g0g {
    public static final g0g b;
    public final d0g a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = c0g.s;
        } else if (i >= 30) {
            b = b0g.r;
        } else {
            b = d0g.b;
        }
    }

    public g0g(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            this.a = new c0g(this, windowInsets);
        } else if (i >= 30) {
            this.a = new b0g(this, windowInsets);
        } else if (i >= 29) {
            this.a = new a0g(this, windowInsets);
        } else if (i >= 28) {
            this.a = new zzf(this, windowInsets);
        } else {
            this.a = new yzf(this, windowInsets);
        }
    }

    public static dx5 e(dx5 dx5Var, int i, int i2, int i3, int i4) {
        int max = Math.max(0, dx5Var.a - i);
        int max2 = Math.max(0, dx5Var.b - i2);
        int max3 = Math.max(0, dx5Var.c - i3);
        int max4 = Math.max(0, dx5Var.d - i4);
        if (max == i && max2 == i2 && max3 == i3 && max4 == i4) {
            return dx5Var;
        }
        return dx5.b(max, max2, max3, max4);
    }

    public static g0g h(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        g0g g0gVar = new g0g(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = fef.a;
            g0g a = ydf.a(view);
            d0g d0gVar = g0gVar.a;
            d0gVar.r(a);
            d0gVar.d(view.getRootView());
            d0gVar.t(view.getWindowSystemUiVisibility());
        }
        return g0gVar;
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
        if (!(obj instanceof g0g)) {
            return false;
        }
        return Objects.equals(this.a, ((g0g) obj).a);
    }

    public final g0g f(int i, int i2, int i3, int i4) {
        wzf szfVar;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 34) {
            szfVar = new vzf(this);
        } else if (i5 >= 30) {
            szfVar = new uzf(this);
        } else if (i5 >= 29) {
            szfVar = new tzf(this);
        } else {
            szfVar = new szf(this);
        }
        szfVar.h(dx5.b(i, i2, i3, i4));
        return szfVar.b();
    }

    public final WindowInsets g() {
        d0g d0gVar = this.a;
        if (d0gVar instanceof xzf) {
            return ((xzf) d0gVar).c;
        }
        return null;
    }

    public final int hashCode() {
        d0g d0gVar = this.a;
        if (d0gVar == null) {
            return 0;
        }
        return d0gVar.hashCode();
    }

    public g0g() {
        this.a = new d0g(this);
    }
}
