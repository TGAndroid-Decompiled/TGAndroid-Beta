package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import java.util.WeakHashMap;
public class b77 {
    public final Context a;
    public final o67 b;
    public final boolean c;
    public final int d;
    public View e;
    public boolean g;
    public h77 h;
    public y67 i;
    public z67 j;
    public int f = 8388611;
    public final z67 k = new z67(this);

    public b77(Context context, o67 o67Var, View view, boolean z, int i, int i2) {
        this.a = context;
        this.b = o67Var;
        this.e = view;
        this.c = z;
        this.d = i;
    }

    public final y67 a() {
        y67 y67Var = this.i;
        if (y67Var == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            a77.a(defaultDisplay, point);
            int min = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(2131165206);
            Context context2 = this.a;
            if (min >= dimensionPixelSize) {
                y67Var = new ge1(context2, this.e, this.d, this.c);
            } else {
                y67Var = new aya(context2, this.b, this.e, this.d, this.c);
            }
            y67Var.l(this.b);
            y67Var.r(this.k);
            y67Var.n(this.e);
            y67Var.h(this.h);
            y67Var.o(this.g);
            y67Var.p(this.f);
            this.i = y67Var;
        }
        return y67Var;
    }

    public final boolean b() {
        y67 y67Var = this.i;
        if (y67Var != null && y67Var.a()) {
            return true;
        }
        return false;
    }

    public void c() {
        this.i = null;
        z67 z67Var = this.j;
        if (z67Var != null) {
            z67Var.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        y67 a = a();
        a.s(z2);
        if (z) {
            int i3 = this.f;
            View view = this.e;
            WeakHashMap weakHashMap = zoc.a;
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
