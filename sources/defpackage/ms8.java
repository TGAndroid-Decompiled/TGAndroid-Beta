package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
public final class ms8 {
    public byte a;
    public final w41 b;
    public final mm e;
    public Drawable i;
    public Drawable j;
    public p59 k;
    public mob l;
    public dd6 r;
    public boolean s;
    public boolean t;
    public int u;
    public long w;
    public short x;
    public final ps8 y;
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

    public ms8(ps8 ps8Var, ns8 ns8Var) {
        this.y = ps8Var;
        this.b = new w41(ps8Var);
        this.e = new mm(ps8Var, 0L, 250L, v43.f);
        d(0, ns8Var.b, ns8Var.c);
        c(xd6.M0(ns8Var.a, null));
    }

    public final void a() {
        float e = this.e.e(false, 1.0f);
        if (e != 1.0f) {
            RectF rectF = this.g;
            float f = rectF.left;
            RectF rectF2 = this.f;
            float S1 = hl.S1(f, rectF2.left, e);
            RectF rectF3 = this.d;
            rectF3.left = S1;
            rectF3.right = hl.S1(rectF.right, rectF2.right, e);
            return;
        }
        this.n = false;
        if (this.o) {
            this.p = true;
        }
    }

    public final float b() {
        boolean z = this.o;
        mm mmVar = this.e;
        if (z) {
            return 1.0f - mmVar.e(false, 1.0f);
        }
        if (!this.n) {
            return 1.0f;
        }
        return mmVar.e(false, 1.0f);
    }

    public final void c(String str) {
        mob mobVar = new mob(str, 11.0f, hl.o());
        mobVar.l(3);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        mobVar.a();
        this.l = mobVar;
    }

    public final void d(int i, int i2, int i3) {
        Drawable drawable;
        Drawable drawable2 = null;
        ps8 ps8Var = this.y;
        if (i != 0) {
            p59 p59Var = new p59(i, hl.M(56.0f), hl.M(56.0f), false, null);
            p59Var.M(ps8Var);
            p59Var.start();
            this.k = p59Var;
        } else {
            this.k = null;
        }
        if (i2 != 0) {
            drawable = ps8Var.getResources().getDrawable(i2).mutate();
        } else {
            drawable = null;
        }
        this.i = drawable;
        if (i3 != 0) {
            drawable2 = ps8Var.getResources().getDrawable(i3).mutate();
        }
        this.j = drawable2;
        p59 p59Var2 = this.k;
        Rect rect = this.h;
        if (p59Var2 != null) {
            p59Var2.setBounds(rect);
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

    public ms8(ps8 ps8Var) {
        this.y = ps8Var;
        this.b = new w41(ps8Var);
        this.e = new mm(ps8Var, 0L, 250L, v43.f);
    }
}
