package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.util.WeakHashMap;
public final class rqd {
    public static final rqd b;
    public final oqd a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = nqd.s;
        } else if (i >= 30) {
            b = mqd.r;
        } else {
            b = oqd.b;
        }
    }

    public rqd(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            this.a = new nqd(this, windowInsets);
        } else if (i >= 30) {
            this.a = new mqd(this, windowInsets);
        } else if (i >= 29) {
            this.a = new lqd(this, windowInsets);
        } else if (i >= 28) {
            this.a = new kqd(this, windowInsets);
        } else {
            this.a = new jqd(this, windowInsets);
        }
    }

    public static b36 e(b36 b36Var, int i, int i2, int i3, int i4) {
        int max = Math.max(0, b36Var.a - i);
        int max2 = Math.max(0, b36Var.b - i2);
        int max3 = Math.max(0, b36Var.c - i3);
        int max4 = Math.max(0, b36Var.d - i4);
        if (max == i && max2 == i2 && max3 == i3 && max4 == i4) {
            return b36Var;
        }
        return b36.b(max, max2, max3, max4);
    }

    public static rqd h(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        rqd rqdVar = new rqd(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = m4d.a;
            rqd a = f4d.a(view);
            oqd oqdVar = rqdVar.a;
            oqdVar.r(a);
            oqdVar.d(view.getRootView());
            oqdVar.t(view.getWindowSystemUiVisibility());
        }
        return rqdVar;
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
        if (!(obj instanceof rqd)) {
            return false;
        }
        return Objects.equals(this.a, ((rqd) obj).a);
    }

    public final rqd f(int i, int i2, int i3, int i4) {
        hqd dqdVar;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 34) {
            dqdVar = new gqd(this);
        } else if (i5 >= 30) {
            dqdVar = new fqd(this);
        } else if (i5 >= 29) {
            dqdVar = new eqd(this);
        } else {
            dqdVar = new dqd(this);
        }
        dqdVar.h(b36.b(i, i2, i3, i4));
        return dqdVar.b();
    }

    public final WindowInsets g() {
        oqd oqdVar = this.a;
        if (oqdVar instanceof iqd) {
            return ((iqd) oqdVar).c;
        }
        return null;
    }

    public final int hashCode() {
        oqd oqdVar = this.a;
        if (oqdVar == null) {
            return 0;
        }
        return oqdVar.hashCode();
    }

    public rqd() {
        this.a = new oqd(this);
    }
}
