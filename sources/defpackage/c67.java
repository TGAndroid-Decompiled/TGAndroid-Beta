package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import java.util.WeakHashMap;
public class c67 {
    public final Context a;
    public final p57 b;
    public final boolean c;
    public final int d;
    public View e;
    public boolean g;
    public i67 h;
    public z57 i;
    public a67 j;
    public int f = 8388611;
    public final a67 k = new a67(this);

    public c67(Context context, p57 p57Var, View view, boolean z, int i, int i2) {
        this.a = context;
        this.b = p57Var;
        this.e = view;
        this.c = z;
        this.d = i;
    }

    public final z57 a() {
        z57 z57Var = this.i;
        if (z57Var == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            b67.a(defaultDisplay, point);
            int min = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(2131165206);
            Context context2 = this.a;
            if (min >= dimensionPixelSize) {
                z57Var = new he1(context2, this.e, this.d, this.c);
            } else {
                z57Var = new yta(context2, this.b, this.e, this.d, this.c);
            }
            z57Var.l(this.b);
            z57Var.r(this.k);
            z57Var.n(this.e);
            z57Var.h(this.h);
            z57Var.o(this.g);
            z57Var.p(this.f);
            this.i = z57Var;
        }
        return z57Var;
    }

    public final boolean b() {
        z57 z57Var = this.i;
        if (z57Var != null && z57Var.a()) {
            return true;
        }
        return false;
    }

    public void c() {
        this.i = null;
        a67 a67Var = this.j;
        if (a67Var != null) {
            a67Var.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        z57 a = a();
        a.s(z2);
        if (z) {
            int i3 = this.f;
            View view = this.e;
            WeakHashMap weakHashMap = fqf.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i -= this.e.getWidth();
            }
            a.q(i);
            a.t(i2);
            int i4 = (int) ((this.a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            a.a = new Rect(i - i4, i2 - i4, i + i4, i2 + i4);
        }
        a.e();
    }
}
