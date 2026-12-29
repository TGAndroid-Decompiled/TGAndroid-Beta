package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import java.util.WeakHashMap;
public class ca7 {
    public final Context a;
    public final p97 b;
    public final boolean c;
    public final int d;
    public View e;
    public boolean g;
    public ia7 h;
    public z97 i;
    public aa7 j;
    public int f = 8388611;
    public final aa7 k = new aa7(this);

    public ca7(Context context, p97 p97Var, View view, boolean z, int i, int i2) {
        this.a = context;
        this.b = p97Var;
        this.e = view;
        this.c = z;
        this.d = i;
    }

    public final z97 a() {
        z97 z97Var = this.i;
        if (z97Var == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            ba7.a(defaultDisplay, point);
            int min = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(2131165206);
            Context context2 = this.a;
            if (min >= dimensionPixelSize) {
                z97Var = new we1(context2, this.e, this.d, this.c);
            } else {
                z97Var = new q0b(context2, this.b, this.e, this.d, this.c);
            }
            z97Var.l(this.b);
            z97Var.r(this.k);
            z97Var.n(this.e);
            z97Var.h(this.h);
            z97Var.o(this.g);
            z97Var.p(this.f);
            this.i = z97Var;
        }
        return z97Var;
    }

    public final boolean b() {
        z97 z97Var = this.i;
        if (z97Var != null && z97Var.a()) {
            return true;
        }
        return false;
    }

    public void c() {
        this.i = null;
        aa7 aa7Var = this.j;
        if (aa7Var != null) {
            aa7Var.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        z97 a = a();
        a.s(z2);
        if (z) {
            int i3 = this.f;
            View view = this.e;
            WeakHashMap weakHashMap = cif.a;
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
