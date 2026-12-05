package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
public final class ov8 {
    public byte a;
    public final u51 b;
    public final um e;
    public Drawable i;
    public Drawable j;
    public u89 k;
    public asb l;
    public gf6 r;
    public boolean s;
    public boolean t;
    public int u;
    public long w;
    public short x;
    public final rv8 y;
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

    public ov8(rv8 rv8Var, pv8 pv8Var) {
        this.y = rv8Var;
        this.b = new u51(rv8Var);
        this.e = new um(rv8Var, 0L, 250L, j63.f);
        d(0, pv8Var.b, pv8Var.c);
        c(ag6.M0(pv8Var.a, null));
    }

    public final void a() {
        float e = this.e.e(false, 1.0f);
        if (e != 1.0f) {
            RectF rectF = this.g;
            float f = rectF.left;
            RectF rectF2 = this.f;
            float T1 = pl.T1(f, rectF2.left, e);
            RectF rectF3 = this.d;
            rectF3.left = T1;
            rectF3.right = pl.T1(rectF.right, rectF2.right, e);
            return;
        }
        this.n = false;
        if (this.o) {
            this.p = true;
        }
    }

    public final float b() {
        boolean z = this.o;
        um umVar = this.e;
        if (z) {
            return 1.0f - umVar.e(false, 1.0f);
        }
        if (!this.n) {
            return 1.0f;
        }
        return umVar.e(false, 1.0f);
    }

    public final void c(String str) {
        asb asbVar = new asb(str, 11.0f, pl.o());
        asbVar.l(3);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        asbVar.a();
        this.l = asbVar;
    }

    public final void d(int i, int i2, int i3) {
        Drawable drawable;
        Drawable drawable2 = null;
        rv8 rv8Var = this.y;
        if (i != 0) {
            u89 u89Var = new u89(i, pl.M(56.0f), pl.M(56.0f), false, null);
            u89Var.N(rv8Var);
            u89Var.start();
            this.k = u89Var;
        } else {
            this.k = null;
        }
        if (i2 != 0) {
            drawable = rv8Var.getResources().getDrawable(i2).mutate();
        } else {
            drawable = null;
        }
        this.i = drawable;
        if (i3 != 0) {
            drawable2 = rv8Var.getResources().getDrawable(i3).mutate();
        }
        this.j = drawable2;
        u89 u89Var2 = this.k;
        Rect rect = this.h;
        if (u89Var2 != null) {
            u89Var2.setBounds(rect);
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

    public ov8(rv8 rv8Var) {
        this.y = rv8Var;
        this.b = new u51(rv8Var);
        this.e = new um(rv8Var, 0L, 250L, j63.f);
    }
}
