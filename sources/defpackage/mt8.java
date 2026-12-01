package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
public final class mt8 {
    public byte a;
    public final h51 b;
    public final lm e;
    public Drawable i;
    public Drawable j;
    public o69 k;
    public ppb l;
    public ae6 r;
    public boolean s;
    public boolean t;
    public int u;
    public long w;
    public short x;
    public final pt8 y;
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

    public mt8(pt8 pt8Var, nt8 nt8Var) {
        this.y = pt8Var;
        this.b = new h51(pt8Var);
        this.e = new lm(pt8Var, 0L, 250L, q53.f);
        d(0, nt8Var.b, nt8Var.c);
        c(ue6.M0(nt8Var.a, null));
    }

    public final void a() {
        float e = this.e.e(false, 1.0f);
        if (e != 1.0f) {
            RectF rectF = this.g;
            float f = rectF.left;
            RectF rectF2 = this.f;
            float S1 = gl.S1(f, rectF2.left, e);
            RectF rectF3 = this.d;
            rectF3.left = S1;
            rectF3.right = gl.S1(rectF.right, rectF2.right, e);
            return;
        }
        this.n = false;
        if (this.o) {
            this.p = true;
        }
    }

    public final float b() {
        boolean z = this.o;
        lm lmVar = this.e;
        if (z) {
            return 1.0f - lmVar.e(false, 1.0f);
        }
        if (!this.n) {
            return 1.0f;
        }
        return lmVar.e(false, 1.0f);
    }

    public final void c(String str) {
        ppb ppbVar = new ppb(str, 11.0f, gl.o());
        ppbVar.l(3);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        ppbVar.a();
        this.l = ppbVar;
    }

    public final void d(int i, int i2, int i3) {
        Drawable drawable;
        Drawable drawable2 = null;
        pt8 pt8Var = this.y;
        if (i != 0) {
            o69 o69Var = new o69(i, gl.M(56.0f), gl.M(56.0f), false, null);
            o69Var.M(pt8Var);
            o69Var.start();
            this.k = o69Var;
        } else {
            this.k = null;
        }
        if (i2 != 0) {
            drawable = pt8Var.getResources().getDrawable(i2).mutate();
        } else {
            drawable = null;
        }
        this.i = drawable;
        if (i3 != 0) {
            drawable2 = pt8Var.getResources().getDrawable(i3).mutate();
        }
        this.j = drawable2;
        o69 o69Var2 = this.k;
        Rect rect = this.h;
        if (o69Var2 != null) {
            o69Var2.setBounds(rect);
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

    public mt8(pt8 pt8Var) {
        this.y = pt8Var;
        this.b = new h51(pt8Var);
        this.e = new lm(pt8Var, 0L, 250L, q53.f);
    }
}
