package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import java.util.WeakHashMap;
public class r67 {
    public final Context a;
    public final e67 b;
    public final boolean c;
    public final int d;
    public View e;
    public boolean g;
    public x67 h;
    public o67 i;
    public p67 j;
    public int f = 8388611;
    public final p67 k = new p67(this);

    public r67(Context context, e67 e67Var, View view, boolean z, int i, int i2) {
        this.a = context;
        this.b = e67Var;
        this.e = view;
        this.c = z;
        this.d = i;
    }

    public final o67 a() {
        o67 o67Var = this.i;
        if (o67Var == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            q67.a(defaultDisplay, point);
            int min = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(2131165206);
            Context context2 = this.a;
            if (min >= dimensionPixelSize) {
                o67Var = new ge1(context2, this.e, this.d, this.c);
            } else {
                o67Var = new nwa(context2, this.b, this.e, this.d, this.c);
            }
            o67Var.l(this.b);
            o67Var.r(this.k);
            o67Var.n(this.e);
            o67Var.g(this.h);
            o67Var.o(this.g);
            o67Var.p(this.f);
            this.i = o67Var;
        }
        return o67Var;
    }

    public final boolean b() {
        o67 o67Var = this.i;
        if (o67Var != null && o67Var.a()) {
            return true;
        }
        return false;
    }

    public void c() {
        this.i = null;
        p67 p67Var = this.j;
        if (p67Var != null) {
            p67Var.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        o67 a = a();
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
