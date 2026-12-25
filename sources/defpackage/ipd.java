package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.util.WeakHashMap;
public final class ipd {
    public static final ipd b;
    public final fpd a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = epd.s;
        } else if (i >= 30) {
            b = dpd.r;
        } else {
            b = fpd.b;
        }
    }

    public ipd(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            this.a = new epd(this, windowInsets);
        } else if (i >= 30) {
            this.a = new dpd(this, windowInsets);
        } else if (i >= 29) {
            this.a = new cpd(this, windowInsets);
        } else if (i >= 28) {
            this.a = new bpd(this, windowInsets);
        } else {
            this.a = new apd(this, windowInsets);
        }
    }

    public static x26 e(x26 x26Var, int i, int i2, int i3, int i4) {
        int max = Math.max(0, x26Var.a - i);
        int max2 = Math.max(0, x26Var.b - i2);
        int max3 = Math.max(0, x26Var.c - i3);
        int max4 = Math.max(0, x26Var.d - i4);
        if (max == i && max2 == i2 && max3 == i3 && max4 == i4) {
            return x26Var;
        }
        return x26.b(max, max2, max3, max4);
    }

    public static ipd h(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        ipd ipdVar = new ipd(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = b3d.a;
            ipd a = u2d.a(view);
            fpd fpdVar = ipdVar.a;
            fpdVar.r(a);
            fpdVar.d(view.getRootView());
            fpdVar.t(view.getWindowSystemUiVisibility());
        }
        return ipdVar;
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
        if (!(obj instanceof ipd)) {
            return false;
        }
        return Objects.equals(this.a, ((ipd) obj).a);
    }

    public final ipd f(int i, int i2, int i3, int i4) {
        yod uodVar;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 34) {
            uodVar = new xod(this);
        } else if (i5 >= 30) {
            uodVar = new wod(this);
        } else if (i5 >= 29) {
            uodVar = new vod(this);
        } else {
            uodVar = new uod(this);
        }
        uodVar.h(x26.b(i, i2, i3, i4));
        return uodVar.b();
    }

    public final WindowInsets g() {
        fpd fpdVar = this.a;
        if (fpdVar instanceof zod) {
            return ((zod) fpdVar).c;
        }
        return null;
    }

    public final int hashCode() {
        fpd fpdVar = this.a;
        if (fpdVar == null) {
            return 0;
        }
        return fpdVar.hashCode();
    }

    public ipd() {
        this.a = new fpd(this);
    }
}
