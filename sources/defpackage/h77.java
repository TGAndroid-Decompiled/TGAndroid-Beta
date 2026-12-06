package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import java.util.WeakHashMap;
public class h77 {
    public final Context a;
    public final u67 b;
    public final boolean c;
    public final int d;
    public View e;
    public boolean g;
    public n77 h;
    public e77 i;
    public f77 j;
    public int f = 8388611;
    public final f77 k = new f77(this);

    public h77(Context context, u67 u67Var, View view, boolean z, int i, int i2) {
        this.a = context;
        this.b = u67Var;
        this.e = view;
        this.c = z;
        this.d = i;
    }

    public final e77 a() {
        e77 e77Var = this.i;
        if (e77Var == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            g77.a(defaultDisplay, point);
            int min = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(2131165206);
            Context context2 = this.a;
            if (min >= dimensionPixelSize) {
                e77Var = new le1(context2, this.e, this.d, this.c);
            } else {
                e77Var = new jya(context2, this.b, this.e, this.d, this.c);
            }
            e77Var.l(this.b);
            e77Var.r(this.k);
            e77Var.n(this.e);
            e77Var.h(this.h);
            e77Var.o(this.g);
            e77Var.p(this.f);
            this.i = e77Var;
        }
        return e77Var;
    }

    public final boolean b() {
        e77 e77Var = this.i;
        if (e77Var != null && e77Var.a()) {
            return true;
        }
        return false;
    }

    public void c() {
        this.i = null;
        f77 f77Var = this.j;
        if (f77Var != null) {
            f77Var.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        e77 a = a();
        a.s(z2);
        if (z) {
            int i3 = this.f;
            View view = this.e;
            WeakHashMap weakHashMap = gpc.a;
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
