package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.util.WeakHashMap;
public final class sbd {
    public static final sbd b;
    public final pbd a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = obd.s;
        } else if (i >= 30) {
            b = nbd.r;
        } else {
            b = pbd.b;
        }
    }

    public sbd(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            this.a = new obd(this, windowInsets);
        } else if (i >= 30) {
            this.a = new nbd(this, windowInsets);
        } else if (i >= 29) {
            this.a = new mbd(this, windowInsets);
        } else if (i >= 28) {
            this.a = new lbd(this, windowInsets);
        } else {
            this.a = new kbd(this, windowInsets);
        }
    }

    public static yv5 e(yv5 yv5Var, int i, int i2, int i3, int i4) {
        int max = Math.max(0, yv5Var.a - i);
        int max2 = Math.max(0, yv5Var.b - i2);
        int max3 = Math.max(0, yv5Var.c - i3);
        int max4 = Math.max(0, yv5Var.d - i4);
        if (max == i && max2 == i2 && max3 == i3 && max4 == i4) {
            return yv5Var;
        }
        return yv5.b(max, max2, max3, max4);
    }

    public static sbd h(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        sbd sbdVar = new sbd(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = aqc.a;
            sbd a = tpc.a(view);
            pbd pbdVar = sbdVar.a;
            pbdVar.r(a);
            pbdVar.d(view.getRootView());
            pbdVar.t(view.getWindowSystemUiVisibility());
        }
        return sbdVar;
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
        if (!(obj instanceof sbd)) {
            return false;
        }
        return Objects.equals(this.a, ((sbd) obj).a);
    }

    public final sbd f(int i, int i2, int i3, int i4) {
        ibd ebdVar;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 34) {
            ebdVar = new hbd(this);
        } else if (i5 >= 30) {
            ebdVar = new gbd(this);
        } else if (i5 >= 29) {
            ebdVar = new fbd(this);
        } else {
            ebdVar = new ebd(this);
        }
        ebdVar.g(yv5.b(i, i2, i3, i4));
        return ebdVar.b();
    }

    public final WindowInsets g() {
        pbd pbdVar = this.a;
        if (pbdVar instanceof jbd) {
            return ((jbd) pbdVar).c;
        }
        return null;
    }

    public final int hashCode() {
        pbd pbdVar = this.a;
        if (pbdVar == null) {
            return 0;
        }
        return pbdVar.hashCode();
    }

    public sbd() {
        this.a = new pbd(this);
    }
}
