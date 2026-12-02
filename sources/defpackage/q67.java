package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import java.util.WeakHashMap;
public class q67 {
    public final Context a;
    public final d67 b;
    public final boolean c;
    public final int d;
    public View e;
    public boolean g;
    public w67 h;
    public n67 i;
    public o67 j;
    public int f = 8388611;
    public final o67 k = new o67(this);

    public q67(Context context, d67 d67Var, View view, boolean z, int i, int i2) {
        this.a = context;
        this.b = d67Var;
        this.e = view;
        this.c = z;
        this.d = i;
    }

    public final n67 a() {
        n67 n67Var = this.i;
        if (n67Var == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            p67.a(defaultDisplay, point);
            int min = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(2131165206);
            Context context2 = this.a;
            if (min >= dimensionPixelSize) {
                n67Var = new fe1(context2, this.e, this.d, this.c);
            } else {
                n67Var = new nwa(context2, this.b, this.e, this.d, this.c);
            }
            n67Var.l(this.b);
            n67Var.r(this.k);
            n67Var.n(this.e);
            n67Var.g(this.h);
            n67Var.o(this.g);
            n67Var.p(this.f);
            this.i = n67Var;
        }
        return n67Var;
    }

    public final boolean b() {
        n67 n67Var = this.i;
        if (n67Var != null && n67Var.a()) {
            return true;
        }
        return false;
    }

    public void c() {
        this.i = null;
        o67 o67Var = this.j;
        if (o67Var != null) {
            o67Var.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        n67 a = a();
        a.s(z2);
        if (z) {
            int i3 = this.f;
            View view = this.e;
            WeakHashMap weakHashMap = knc.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i -= this.e.getWidth();
            }
            a.q(i);
            a.t(i2);
            int i4 = (int) ((this.a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            a.a = new Rect(i - i4, i2 - i4, i + i4, i2 + i4);
        }
        a.h();
    }
}
