package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.util.WeakHashMap;
public final class pdd {
    public static final pdd b;
    public final mdd a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = ldd.s;
        } else if (i >= 30) {
            b = kdd.r;
        } else {
            b = mdd.b;
        }
    }

    public pdd(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            this.a = new ldd(this, windowInsets);
        } else if (i >= 30) {
            this.a = new kdd(this, windowInsets);
        } else if (i >= 29) {
            this.a = new jdd(this, windowInsets);
        } else if (i >= 28) {
            this.a = new idd(this, windowInsets);
        } else {
            this.a = new hdd(this, windowInsets);
        }
    }

    public static vw5 e(vw5 vw5Var, int i, int i2, int i3, int i4) {
        int max = Math.max(0, vw5Var.a - i);
        int max2 = Math.max(0, vw5Var.b - i2);
        int max3 = Math.max(0, vw5Var.c - i3);
        int max4 = Math.max(0, vw5Var.d - i4);
        if (max == i && max2 == i2 && max3 == i3 && max4 == i4) {
            return vw5Var;
        }
        return vw5.b(max, max2, max3, max4);
    }

    public static pdd h(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        pdd pddVar = new pdd(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = trc.a;
            pdd a = mrc.a(view);
            mdd mddVar = pddVar.a;
            mddVar.r(a);
            mddVar.d(view.getRootView());
            mddVar.t(view.getWindowSystemUiVisibility());
        }
        return pddVar;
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
        if (!(obj instanceof pdd)) {
            return false;
        }
        return Objects.equals(this.a, ((pdd) obj).a);
    }

    public final pdd f(int i, int i2, int i3, int i4) {
        fdd bddVar;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 34) {
            bddVar = new edd(this);
        } else if (i5 >= 30) {
            bddVar = new ddd(this);
        } else if (i5 >= 29) {
            bddVar = new cdd(this);
        } else {
            bddVar = new bdd(this);
        }
        bddVar.h(vw5.b(i, i2, i3, i4));
        return bddVar.b();
    }

    public final WindowInsets g() {
        mdd mddVar = this.a;
        if (mddVar instanceof gdd) {
            return ((gdd) mddVar).c;
        }
        return null;
    }

    public final int hashCode() {
        mdd mddVar = this.a;
        if (mddVar == null) {
            return 0;
        }
        return mddVar.hashCode();
    }

    public pdd() {
        this.a = new mdd(this);
    }
}
