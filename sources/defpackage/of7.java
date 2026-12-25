package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import java.util.WeakHashMap;
public class of7 {
    public final Context a;
    public final bf7 b;
    public final boolean c;
    public final int d;
    public View e;
    public boolean g;
    public uf7 h;
    public lf7 i;
    public mf7 j;
    public int f = 8388611;
    public final mf7 k = new mf7(this);

    public of7(Context context, bf7 bf7Var, View view, boolean z, int i, int i2) {
        this.a = context;
        this.b = bf7Var;
        this.e = view;
        this.c = z;
        this.d = i;
    }

    public final lf7 a() {
        lf7 lf7Var = this.i;
        if (lf7Var == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            nf7.a(defaultDisplay, point);
            int min = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(2131165206);
            Context context2 = this.a;
            if (min >= dimensionPixelSize) {
                lf7Var = new ig1(context2, this.e, this.d, this.c);
            } else {
                lf7Var = new f9b(context2, this.b, this.e, this.d, this.c);
            }
            lf7Var.l(this.b);
            lf7Var.r(this.k);
            lf7Var.n(this.e);
            lf7Var.h(this.h);
            lf7Var.o(this.g);
            lf7Var.p(this.f);
            this.i = lf7Var;
        }
        return lf7Var;
    }

    public final boolean b() {
        lf7 lf7Var = this.i;
        if (lf7Var != null && lf7Var.a()) {
            return true;
        }
        return false;
    }

    public void c() {
        this.i = null;
        mf7 mf7Var = this.j;
        if (mf7Var != null) {
            mf7Var.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        lf7 a = a();
        a.s(z2);
        if (z) {
            int i3 = this.f;
            View view = this.e;
            WeakHashMap weakHashMap = b3d.a;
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
