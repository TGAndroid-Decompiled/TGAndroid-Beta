package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import java.util.WeakHashMap;
public class p67 {
    public final Context a;
    public final c67 b;
    public final boolean c;
    public final int d;
    public View e;
    public boolean g;
    public v67 h;
    public m67 i;
    public n67 j;
    public int f = 8388611;
    public final n67 k = new n67(this);

    public p67(Context context, c67 c67Var, View view, boolean z, int i, int i2) {
        this.a = context;
        this.b = c67Var;
        this.e = view;
        this.c = z;
        this.d = i;
    }

    public final m67 a() {
        m67 m67Var = this.i;
        if (m67Var == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            o67.a(defaultDisplay, point);
            int min = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(2131165206);
            Context context2 = this.a;
            if (min >= dimensionPixelSize) {
                m67Var = new fe1(context2, this.e, this.d, this.c);
            } else {
                m67Var = new mwa(context2, this.b, this.e, this.d, this.c);
            }
            m67Var.l(this.b);
            m67Var.r(this.k);
            m67Var.n(this.e);
            m67Var.g(this.h);
            m67Var.o(this.g);
            m67Var.p(this.f);
            this.i = m67Var;
        }
        return m67Var;
    }

    public final boolean b() {
        m67 m67Var = this.i;
        if (m67Var != null && m67Var.a()) {
            return true;
        }
        return false;
    }

    public void c() {
        this.i = null;
        n67 n67Var = this.j;
        if (n67Var != null) {
            n67Var.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        m67 a = a();
        a.s(z2);
        if (z) {
            int i3 = this.f;
            View view = this.e;
            WeakHashMap weakHashMap = jnc.a;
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
