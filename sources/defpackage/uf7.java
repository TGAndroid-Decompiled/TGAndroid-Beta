package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import java.util.WeakHashMap;
public class uf7 {
    public final Context a;
    public final hf7 b;
    public final boolean c;
    public final int d;
    public View e;
    public boolean g;
    public ag7 h;
    public rf7 i;
    public sf7 j;
    public int f = 8388611;
    public final sf7 k = new sf7(this);

    public uf7(Context context, hf7 hf7Var, View view, boolean z, int i, int i2) {
        this.a = context;
        this.b = hf7Var;
        this.e = view;
        this.c = z;
        this.d = i;
    }

    public final rf7 a() {
        rf7 rf7Var = this.i;
        if (rf7Var == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            tf7.a(defaultDisplay, point);
            int min = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(2131165206);
            Context context2 = this.a;
            if (min >= dimensionPixelSize) {
                rf7Var = new eg1(context2, this.e, this.d, this.c);
            } else {
                rf7Var = new x9b(context2, this.b, this.e, this.d, this.c);
            }
            rf7Var.l(this.b);
            rf7Var.r(this.k);
            rf7Var.n(this.e);
            rf7Var.h(this.h);
            rf7Var.o(this.g);
            rf7Var.p(this.f);
            this.i = rf7Var;
        }
        return rf7Var;
    }

    public final boolean b() {
        rf7 rf7Var = this.i;
        if (rf7Var != null && rf7Var.a()) {
            return true;
        }
        return false;
    }

    public void c() {
        this.i = null;
        sf7 sf7Var = this.j;
        if (sf7Var != null) {
            sf7Var.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        rf7 a = a();
        a.s(z2);
        if (z) {
            int i3 = this.f;
            View view = this.e;
            WeakHashMap weakHashMap = sne.a;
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
