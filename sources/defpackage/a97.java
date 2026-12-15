package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import java.util.WeakHashMap;
public class a97 {
    public final Context a;
    public final n87 b;
    public final boolean c;
    public final int d;
    public View e;
    public boolean g;
    public g97 h;
    public x87 i;
    public y87 j;
    public int f = 8388611;
    public final y87 k = new y87(this);

    public a97(Context context, n87 n87Var, View view, boolean z, int i, int i2) {
        this.a = context;
        this.b = n87Var;
        this.e = view;
        this.c = z;
        this.d = i;
    }

    public final x87 a() {
        x87 x87Var = this.i;
        if (x87Var == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            z87.a(defaultDisplay, point);
            int min = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(2131165206);
            Context context2 = this.a;
            if (min >= dimensionPixelSize) {
                x87Var = new te1(context2, this.e, this.d, this.c);
            } else {
                x87Var = new p0b(context2, this.b, this.e, this.d, this.c);
            }
            x87Var.l(this.b);
            x87Var.r(this.k);
            x87Var.n(this.e);
            x87Var.h(this.h);
            x87Var.o(this.g);
            x87Var.p(this.f);
            this.i = x87Var;
        }
        return x87Var;
    }

    public final boolean b() {
        x87 x87Var = this.i;
        if (x87Var != null && x87Var.a()) {
            return true;
        }
        return false;
    }

    public void c() {
        this.i = null;
        y87 y87Var = this.j;
        if (y87Var != null) {
            y87Var.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        x87 a = a();
        a.s(z2);
        if (z) {
            int i3 = this.f;
            View view = this.e;
            WeakHashMap weakHashMap = vrc.a;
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
