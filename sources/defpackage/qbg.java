package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.util.WeakHashMap;
public final class qbg {
    public static final qbg b;
    public final nbg a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = mbg.s;
        } else if (i >= 30) {
            b = lbg.r;
        } else {
            b = nbg.b;
        }
    }

    public qbg(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            this.a = new mbg(this, windowInsets);
        } else if (i >= 30) {
            this.a = new lbg(this, windowInsets);
        } else if (i >= 29) {
            this.a = new kbg(this, windowInsets);
        } else if (i >= 28) {
            this.a = new jbg(this, windowInsets);
        } else {
            this.a = new ibg(this, windowInsets);
        }
    }

    public static ut5 e(ut5 ut5Var, int i, int i2, int i3, int i4) {
        int max = Math.max(0, ut5Var.a - i);
        int max2 = Math.max(0, ut5Var.b - i2);
        int max3 = Math.max(0, ut5Var.c - i3);
        int max4 = Math.max(0, ut5Var.d - i4);
        if (max == i && max2 == i2 && max3 == i3 && max4 == i4) {
            return ut5Var;
        }
        return ut5.b(max, max2, max3, max4);
    }

    public static qbg h(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        qbg qbgVar = new qbg(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = fqf.a;
            qbg a = ypf.a(view);
            nbg nbgVar = qbgVar.a;
            nbgVar.r(a);
            nbgVar.d(view.getRootView());
            nbgVar.t(view.getWindowSystemUiVisibility());
        }
        return qbgVar;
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
        if (!(obj instanceof qbg)) {
            return false;
        }
        return Objects.equals(this.a, ((qbg) obj).a);
    }

    public final qbg f(int i, int i2, int i3, int i4) {
        gbg cbgVar;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 34) {
            cbgVar = new fbg(this);
        } else if (i5 >= 30) {
            cbgVar = new ebg(this);
        } else if (i5 >= 29) {
            cbgVar = new dbg(this);
        } else {
            cbgVar = new cbg(this);
        }
        cbgVar.h(ut5.b(i, i2, i3, i4));
        return cbgVar.b();
    }

    public final WindowInsets g() {
        nbg nbgVar = this.a;
        if (nbgVar instanceof hbg) {
            return ((hbg) nbgVar).c;
        }
        return null;
    }

    public final int hashCode() {
        nbg nbgVar = this.a;
        if (nbgVar == null) {
            return 0;
        }
        return nbgVar.hashCode();
    }

    public qbg() {
        this.a = new nbg(this);
    }
}
