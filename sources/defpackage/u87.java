package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import java.util.WeakHashMap;
public class u87 {
    public final Context a;
    public final h87 b;
    public final boolean c;
    public final int d;
    public View e;
    public boolean g;
    public a97 h;
    public r87 i;
    public s87 j;
    public int f = 8388611;
    public final s87 k = new s87(this);

    public u87(Context context, h87 h87Var, View view, boolean z, int i, int i2) {
        this.a = context;
        this.b = h87Var;
        this.e = view;
        this.c = z;
        this.d = i;
    }

    public final r87 a() {
        r87 r87Var = this.i;
        if (r87Var == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            t87.a(defaultDisplay, point);
            int min = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(2131165206);
            Context context2 = this.a;
            if (min >= dimensionPixelSize) {
                r87Var = new te1(context2, this.e, this.d, this.c);
            } else {
                r87Var = new j0b(context2, this.b, this.e, this.d, this.c);
            }
            r87Var.l(this.b);
            r87Var.r(this.k);
            r87Var.n(this.e);
            r87Var.h(this.h);
            r87Var.o(this.g);
            r87Var.p(this.f);
            this.i = r87Var;
        }
        return r87Var;
    }

    public final boolean b() {
        r87 r87Var = this.i;
        if (r87Var != null && r87Var.a()) {
            return true;
        }
        return false;
    }

    public void c() {
        this.i = null;
        s87 s87Var = this.j;
        if (s87Var != null) {
            s87Var.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        r87 a = a();
        a.s(z2);
        if (z) {
            int i3 = this.f;
            View view = this.e;
            WeakHashMap weakHashMap = jrc.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i -= this.e.getWidth();
            }
            a.q(i);
            a.t(i2);
            int i4 = (int) ((this.a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            a.a = new Rect(i - i4, i2 - i4, i + i4, i2 + i4);
        }
        a.f();
    }
}
