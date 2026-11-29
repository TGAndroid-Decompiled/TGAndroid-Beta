package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import java.util.WeakHashMap;
public class q47 {
    public final Context a;
    public final d47 b;
    public final boolean c;
    public final int d;
    public View e;
    public boolean g;
    public w47 h;
    public n47 i;
    public o47 j;
    public int f = 8388611;
    public final o47 k = new o47(this);

    public q47(Context context, d47 d47Var, View view, boolean z, int i, int i2) {
        this.a = context;
        this.b = d47Var;
        this.e = view;
        this.c = z;
        this.d = i;
    }

    public final n47 a() {
        n47 n47Var = this.i;
        if (n47Var == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            p47.a(defaultDisplay, point);
            int min = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(2131165206);
            Context context2 = this.a;
            if (min >= dimensionPixelSize) {
                n47Var = new ge1(context2, this.e, this.d, this.c);
            } else {
                n47Var = new qta(context2, this.b, this.e, this.d, this.c);
            }
            n47Var.l(this.b);
            n47Var.r(this.k);
            n47Var.n(this.e);
            n47Var.h(this.h);
            n47Var.o(this.g);
            n47Var.p(this.f);
            this.i = n47Var;
        }
        return n47Var;
    }

    public final boolean b() {
        n47 n47Var = this.i;
        if (n47Var != null && n47Var.a()) {
            return true;
        }
        return false;
    }

    public void c() {
        this.i = null;
        o47 o47Var = this.j;
        if (o47Var != null) {
            o47Var.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        n47 a = a();
        a.s(z2);
        if (z) {
            int i3 = this.f;
            View view = this.e;
            WeakHashMap weakHashMap = lkc.a;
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
