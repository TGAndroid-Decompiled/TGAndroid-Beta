package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.util.WeakHashMap;
public final class bhd {
    public static final bhd b;
    public final ygd a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = xgd.s;
        } else if (i >= 30) {
            b = wgd.r;
        } else {
            b = ygd.b;
        }
    }

    public bhd(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            this.a = new xgd(this, windowInsets);
        } else if (i >= 30) {
            this.a = new wgd(this, windowInsets);
        } else if (i >= 29) {
            this.a = new vgd(this, windowInsets);
        } else if (i >= 28) {
            this.a = new ugd(this, windowInsets);
        } else {
            this.a = new tgd(this, windowInsets);
        }
    }

    public static hx5 e(hx5 hx5Var, int i, int i2, int i3, int i4) {
        int max = Math.max(0, hx5Var.a - i);
        int max2 = Math.max(0, hx5Var.b - i2);
        int max3 = Math.max(0, hx5Var.c - i3);
        int max4 = Math.max(0, hx5Var.d - i4);
        if (max == i && max2 == i2 && max3 == i3 && max4 == i4) {
            return hx5Var;
        }
        return hx5.b(max, max2, max3, max4);
    }

    public static bhd h(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        bhd bhdVar = new bhd(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = cvc.a;
            bhd a = vuc.a(view);
            ygd ygdVar = bhdVar.a;
            ygdVar.r(a);
            ygdVar.d(view.getRootView());
            ygdVar.t(view.getWindowSystemUiVisibility());
        }
        return bhdVar;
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
        if (!(obj instanceof bhd)) {
            return false;
        }
        return Objects.equals(this.a, ((bhd) obj).a);
    }

    public final bhd f(int i, int i2, int i3, int i4) {
        rgd ngdVar;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 34) {
            ngdVar = new qgd(this);
        } else if (i5 >= 30) {
            ngdVar = new pgd(this);
        } else if (i5 >= 29) {
            ngdVar = new ogd(this);
        } else {
            ngdVar = new ngd(this);
        }
        ngdVar.h(hx5.b(i, i2, i3, i4));
        return ngdVar.b();
    }

    public final WindowInsets g() {
        ygd ygdVar = this.a;
        if (ygdVar instanceof sgd) {
            return ((sgd) ygdVar).c;
        }
        return null;
    }

    public final int hashCode() {
        ygd ygdVar = this.a;
        if (ygdVar == null) {
            return 0;
        }
        return ygdVar.hashCode();
    }

    public bhd() {
        this.a = new ygd(this);
    }
}
