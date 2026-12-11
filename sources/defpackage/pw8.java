package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
public final class pw8 {
    public byte a;
    public final e61 b;
    public final fn e;
    public Drawable i;
    public Drawable j;
    public z99 k;
    public ysb l;
    public pg6 r;
    public boolean s;
    public boolean t;
    public int u;
    public long w;
    public short x;
    public final sw8 y;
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

    public pw8(sw8 sw8Var, qw8 qw8Var) {
        this.y = sw8Var;
        this.b = new e61(sw8Var);
        this.e = new fn(sw8Var, 0L, 250L, r63.f);
        d(0, qw8Var.b, qw8Var.c);
        c(jh6.M0(qw8Var.a, null));
    }

    public final void a() {
        float e = this.e.e(false, 1.0f);
        if (e != 1.0f) {
            RectF rectF = this.g;
            float f = rectF.left;
            RectF rectF2 = this.f;
            float U1 = am.U1(f, rectF2.left, e);
            RectF rectF3 = this.d;
            rectF3.left = U1;
            rectF3.right = am.U1(rectF.right, rectF2.right, e);
            return;
        }
        this.n = false;
        if (this.o) {
            this.p = true;
        }
    }

    public final float b() {
        boolean z = this.o;
        fn fnVar = this.e;
        if (z) {
            return 1.0f - fnVar.e(false, 1.0f);
        }
        if (!this.n) {
            return 1.0f;
        }
        return fnVar.e(false, 1.0f);
    }

    public final void c(String str) {
        ysb ysbVar = new ysb(str, 11.0f, am.o());
        ysbVar.l(3);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        ysbVar.a();
        this.l = ysbVar;
    }

    public final void d(int i, int i2, int i3) {
        Drawable drawable;
        Drawable drawable2 = null;
        sw8 sw8Var = this.y;
        if (i != 0) {
            z99 z99Var = new z99(i, am.M(56.0f), am.M(56.0f), false, null);
            z99Var.N(sw8Var);
            z99Var.start();
            this.k = z99Var;
        } else {
            this.k = null;
        }
        if (i2 != 0) {
            drawable = sw8Var.getResources().getDrawable(i2).mutate();
        } else {
            drawable = null;
        }
        this.i = drawable;
        if (i3 != 0) {
            drawable2 = sw8Var.getResources().getDrawable(i3).mutate();
        }
        this.j = drawable2;
        z99 z99Var2 = this.k;
        Rect rect = this.h;
        if (z99Var2 != null) {
            z99Var2.setBounds(rect);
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

    public pw8(sw8 sw8Var) {
        this.y = sw8Var;
        this.b = new e61(sw8Var);
        this.e = new fn(sw8Var, 0L, 250L, r63.f);
    }
}
