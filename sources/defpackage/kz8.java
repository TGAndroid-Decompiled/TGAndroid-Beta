package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
public final class kz8 {
    public byte a;
    public final b61 b;
    public final gn e;
    public Drawable i;
    public Drawable j;
    public cd9 k;
    public dxb l;
    public ci6 r;
    public boolean s;
    public boolean t;
    public int u;
    public long w;
    public short x;
    public final nz8 y;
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

    public kz8(nz8 nz8Var, lz8 lz8Var) {
        this.y = nz8Var;
        this.b = new b61(nz8Var);
        this.e = new gn(nz8Var, 0L, 250L, a73.f);
        d(0, lz8Var.b, lz8Var.c);
        c(wi6.M0(lz8Var.a, null));
    }

    public final void a() {
        float f = this.e.f(false, 1.0f);
        if (f != 1.0f) {
            RectF rectF = this.g;
            float f2 = rectF.left;
            RectF rectF2 = this.f;
            float V1 = bm.V1(f2, rectF2.left, f);
            RectF rectF3 = this.d;
            rectF3.left = V1;
            rectF3.right = bm.V1(rectF.right, rectF2.right, f);
            return;
        }
        this.n = false;
        if (this.o) {
            this.p = true;
        }
    }

    public final float b() {
        boolean z = this.o;
        gn gnVar = this.e;
        if (z) {
            return 1.0f - gnVar.f(false, 1.0f);
        }
        if (!this.n) {
            return 1.0f;
        }
        return gnVar.f(false, 1.0f);
    }

    public final void c(String str) {
        dxb dxbVar = new dxb(str, 11.0f, bm.o());
        dxbVar.l(3);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        dxbVar.a();
        this.l = dxbVar;
    }

    public final void d(int i, int i2, int i3) {
        Drawable drawable;
        Drawable drawable2 = null;
        nz8 nz8Var = this.y;
        if (i != 0) {
            cd9 cd9Var = new cd9(i, bm.M(56.0f), bm.M(56.0f), false, null);
            cd9Var.N(nz8Var);
            cd9Var.start();
            this.k = cd9Var;
        } else {
            this.k = null;
        }
        if (i2 != 0) {
            drawable = nz8Var.getResources().getDrawable(i2).mutate();
        } else {
            drawable = null;
        }
        this.i = drawable;
        if (i3 != 0) {
            drawable2 = nz8Var.getResources().getDrawable(i3).mutate();
        }
        this.j = drawable2;
        cd9 cd9Var2 = this.k;
        Rect rect = this.h;
        if (cd9Var2 != null) {
            cd9Var2.setBounds(rect);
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

    public kz8(nz8 nz8Var) {
        this.y = nz8Var;
        this.b = new b61(nz8Var);
        this.e = new gn(nz8Var, 0L, 250L, a73.f);
    }
}
