package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
public final class au8 {
    public byte a;
    public final a61 b;
    public final un e;
    public Drawable i;
    public Drawable j;
    public a79 k;
    public ore l;
    public ge6 r;
    public boolean s;
    public boolean t;
    public int u;
    public long w;
    public short x;
    public final du8 y;
    public final RectF c = new RectF();
    public final RectF d = new RectF();
    public final RectF f = new RectF();
    public final RectF g = new RectF();
    public final Rect h = new Rect();
    public float m = 1.0f;
    public boolean n = false;
    public boolean o = false;
    public boolean p = false;
    public final float q = 1.0f;
    public short v = 0;

    public au8(du8 du8Var, bu8 bu8Var) {
        this.y = du8Var;
        this.b = new a61(du8Var);
        this.e = new un(du8Var, 0L, 250L, t43.f);
        d(0, bu8Var.b, bu8Var.c);
        c(rf6.M0(bu8Var.a, null));
    }

    public final void a() {
        float f = this.e.f(false, 1.0f);
        if (f != 1.0f) {
            RectF rectF = this.g;
            float f2 = rectF.left;
            RectF rectF2 = this.f;
            float V1 = pm.V1(f2, rectF2.left, f);
            RectF rectF3 = this.d;
            rectF3.left = V1;
            rectF3.right = pm.V1(rectF.right, rectF2.right, f);
            return;
        }
        this.n = false;
        if (this.o) {
            this.p = true;
        }
    }

    public final float b() {
        boolean z = this.o;
        un unVar = this.e;
        if (z) {
            return 1.0f - unVar.f(false, 1.0f);
        }
        if (!this.n) {
            return 1.0f;
        }
        return unVar.f(false, 1.0f);
    }

    public final void c(String str) {
        ore oreVar = new ore(str, 11.0f, pm.o());
        oreVar.l(3);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        oreVar.a();
        this.l = oreVar;
    }

    public final void d(int i, int i2, int i3) {
        Drawable drawable;
        Drawable drawable2 = null;
        du8 du8Var = this.y;
        if (i != 0) {
            a79 a79Var = new a79(i, pm.M(56.0f), pm.M(56.0f), false, null);
            a79Var.N(du8Var);
            a79Var.start();
            this.k = a79Var;
        } else {
            this.k = null;
        }
        if (i2 != 0) {
            drawable = du8Var.getResources().getDrawable(i2).mutate();
        } else {
            drawable = null;
        }
        this.i = drawable;
        if (i3 != 0) {
            drawable2 = du8Var.getResources().getDrawable(i3).mutate();
        }
        this.j = drawable2;
        a79 a79Var2 = this.k;
        Rect rect = this.h;
        if (a79Var2 != null) {
            a79Var2.setBounds(rect);
        }
        Drawable drawable3 = this.i;
        if (drawable3 != null) {
            drawable3.setBounds(rect);
        }
        Drawable drawable4 = this.j;
        if (drawable4 != null) {
            drawable4.setBounds(rect);
        }
    }

    public au8(du8 du8Var) {
        this.y = du8Var;
        this.b = new a61(du8Var);
        this.e = new un(du8Var, 0L, 250L, t43.f);
    }
}
