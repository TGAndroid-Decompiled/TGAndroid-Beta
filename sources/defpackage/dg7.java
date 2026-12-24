package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import java.util.WeakHashMap;
public class dg7 {
    public final Context a;
    public final qf7 b;
    public final boolean c;
    public final int d;
    public View e;
    public boolean g;
    public jg7 h;
    public ag7 i;
    public bg7 j;
    public int f = 8388611;
    public final bg7 k = new bg7(this);

    public dg7(Context context, qf7 qf7Var, View view, boolean z, int i, int i2) {
        this.a = context;
        this.b = qf7Var;
        this.e = view;
        this.c = z;
        this.d = i;
    }

    public final ag7 a() {
        ag7 ag7Var = this.i;
        if (ag7Var == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            cg7.a(defaultDisplay, point);
            int min = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(2131165206);
            Context context2 = this.a;
            if (min >= dimensionPixelSize) {
                ag7Var = new kg1(context2, this.e, this.d, this.c);
            } else {
                ag7Var = new eab(context2, this.b, this.e, this.d, this.c);
            }
            ag7Var.l(this.b);
            ag7Var.r(this.k);
            ag7Var.n(this.e);
            ag7Var.h(this.h);
            ag7Var.o(this.g);
            ag7Var.p(this.f);
            this.i = ag7Var;
        }
        return ag7Var;
    }

    public final boolean b() {
        ag7 ag7Var = this.i;
        if (ag7Var != null && ag7Var.a()) {
            return true;
        }
        return false;
    }

    public void c() {
        this.i = null;
        bg7 bg7Var = this.j;
        if (bg7Var != null) {
            bg7Var.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        ag7 a = a();
        a.s(z2);
        if (z) {
            int i3 = this.f;
            View view = this.e;
            WeakHashMap weakHashMap = m4d.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i -= this.e.getWidth();
            }
            a.q(i);
            a.t(i2);
            int i4 = (int) ((this.a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            a.a = new Rect(i - i4, i2 - i4, i + i4, i2 + i4);
        }
        a.g();
    }
}
