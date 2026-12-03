package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
public final class gu8 {
    public byte a;
    public final t51 b;
    public final tm e;
    public Drawable i;
    public Drawable j;
    public k79 k;
    public mqb l;
    public ue6 r;
    public boolean s;
    public boolean t;
    public int u;
    public long w;
    public short x;
    public final ju8 y;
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

    public gu8(ju8 ju8Var, hu8 hu8Var) {
        this.y = ju8Var;
        this.b = new t51(ju8Var);
        this.e = new tm(ju8Var, 0L, 250L, j63.f);
        d(0, hu8Var.b, hu8Var.c);
        c(of6.M0(hu8Var.a, null));
    }

    public final void a() {
        float e = this.e.e(false, 1.0f);
        if (e != 1.0f) {
            RectF rectF = this.g;
            float f = rectF.left;
            RectF rectF2 = this.f;
            float S1 = ol.S1(f, rectF2.left, e);
            RectF rectF3 = this.d;
            rectF3.left = S1;
            rectF3.right = ol.S1(rectF.right, rectF2.right, e);
            return;
        }
        this.n = false;
        if (this.o) {
            this.p = true;
        }
    }

    public final float b() {
        boolean z = this.o;
        tm tmVar = this.e;
        if (z) {
            return 1.0f - tmVar.e(false, 1.0f);
        }
        if (!this.n) {
            return 1.0f;
        }
        return tmVar.e(false, 1.0f);
    }

    public final void c(String str) {
        mqb mqbVar = new mqb(str, 11.0f, ol.o());
        mqbVar.l(3);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        mqbVar.a();
        this.l = mqbVar;
    }

    public final void d(int i, int i2, int i3) {
        Drawable drawable;
        Drawable drawable2 = null;
        ju8 ju8Var = this.y;
        if (i != 0) {
            k79 k79Var = new k79(i, ol.M(56.0f), ol.M(56.0f), false, null);
            k79Var.N(ju8Var);
            k79Var.start();
            this.k = k79Var;
        } else {
            this.k = null;
        }
        if (i2 != 0) {
            drawable = ju8Var.getResources().getDrawable(i2).mutate();
        } else {
            drawable = null;
        }
        this.i = drawable;
        if (i3 != 0) {
            drawable2 = ju8Var.getResources().getDrawable(i3).mutate();
        }
        this.j = drawable2;
        k79 k79Var2 = this.k;
        Rect rect = this.h;
        if (k79Var2 != null) {
            k79Var2.setBounds(rect);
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

    public gu8(ju8 ju8Var) {
        this.y = ju8Var;
        this.b = new t51(ju8Var);
        this.e = new tm(ju8Var, 0L, 250L, j63.f);
    }
}
