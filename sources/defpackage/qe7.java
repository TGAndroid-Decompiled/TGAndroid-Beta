package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import java.util.WeakHashMap;
public class qe7 {
    public final Context a;
    public final de7 b;
    public final boolean c;
    public final int d;
    public View e;
    public boolean g;
    public we7 h;
    public ne7 i;
    public oe7 j;
    public int f = 8388611;
    public final oe7 k = new oe7(this);

    public qe7(Context context, de7 de7Var, View view, boolean z, int i, int i2) {
        this.a = context;
        this.b = de7Var;
        this.e = view;
        this.c = z;
        this.d = i;
    }

    public final ne7 a() {
        ne7 ne7Var = this.i;
        if (ne7Var == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            pe7.a(defaultDisplay, point);
            int min = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(2131165206);
            Context context2 = this.a;
            if (min >= dimensionPixelSize) {
                ne7Var = new kf1(context2, this.e, this.d, this.c);
            } else {
                ne7Var = new i8b(context2, this.b, this.e, this.d, this.c);
            }
            ne7Var.l(this.b);
            ne7Var.r(this.k);
            ne7Var.n(this.e);
            ne7Var.h(this.h);
            ne7Var.o(this.g);
            ne7Var.p(this.f);
            this.i = ne7Var;
        }
        return ne7Var;
    }

    public final boolean b() {
        ne7 ne7Var = this.i;
        if (ne7Var != null && ne7Var.a()) {
            return true;
        }
        return false;
    }

    public void c() {
        this.i = null;
        oe7 oe7Var = this.j;
        if (oe7Var != null) {
            oe7Var.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        ne7 a = a();
        a.s(z2);
        if (z) {
            int i3 = this.f;
            View view = this.e;
            WeakHashMap weakHashMap = c2d.a;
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
