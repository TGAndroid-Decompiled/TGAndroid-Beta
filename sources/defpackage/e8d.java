package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.util.WeakHashMap;
public final class e8d {
    public static final e8d b;
    public final b8d a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = a8d.s;
        } else if (i >= 30) {
            b = z7d.r;
        } else {
            b = b8d.b;
        }
    }

    public e8d(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            this.a = new a8d(this, windowInsets);
        } else if (i >= 30) {
            this.a = new z7d(this, windowInsets);
        } else if (i >= 29) {
            this.a = new y7d(this, windowInsets);
        } else if (i >= 28) {
            this.a = new x7d(this, windowInsets);
        } else {
            this.a = new w7d(this, windowInsets);
        }
    }

    public static lt5 e(lt5 lt5Var, int i, int i2, int i3, int i4) {
        int max = Math.max(0, lt5Var.a - i);
        int max2 = Math.max(0, lt5Var.b - i2);
        int max3 = Math.max(0, lt5Var.c - i3);
        int max4 = Math.max(0, lt5Var.d - i4);
        if (max == i && max2 == i2 && max3 == i3 && max4 == i4) {
            return lt5Var;
        }
        return lt5.b(max, max2, max3, max4);
    }

    public static e8d h(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        e8d e8dVar = new e8d(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = lmc.a;
            e8d a = emc.a(view);
            b8d b8dVar = e8dVar.a;
            b8dVar.r(a);
            b8dVar.d(view.getRootView());
            b8dVar.t(view.getWindowSystemUiVisibility());
        }
        return e8dVar;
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
        if (!(obj instanceof e8d)) {
            return false;
        }
        return Objects.equals(this.a, ((e8d) obj).a);
    }

    public final e8d f(int i, int i2, int i3, int i4) {
        u7d q7dVar;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 34) {
            q7dVar = new t7d(this);
        } else if (i5 >= 30) {
            q7dVar = new s7d(this);
        } else if (i5 >= 29) {
            q7dVar = new r7d(this);
        } else {
            q7dVar = new q7d(this);
        }
        q7dVar.g(lt5.b(i, i2, i3, i4));
        return q7dVar.b();
    }

    public final WindowInsets g() {
        b8d b8dVar = this.a;
        if (b8dVar instanceof v7d) {
            return ((v7d) b8dVar).c;
        }
        return null;
    }

    public final int hashCode() {
        b8d b8dVar = this.a;
        if (b8dVar == null) {
            return 0;
        }
        return b8dVar.hashCode();
    }

    public e8d() {
        this.a = new b8d(this);
    }
}
