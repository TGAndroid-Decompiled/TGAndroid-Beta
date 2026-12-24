package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
public final class c69 {
    public byte a;
    public final v71 b;
    public final io e;
    public Drawable i;
    public Drawable j;
    public vj9 k;
    public z4c l;
    public do6 r;
    public boolean s;
    public boolean t;
    public int u;
    public long w;
    public short x;
    public final f69 y;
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

    public c69(f69 f69Var, d69 d69Var) {
        this.y = f69Var;
        this.b = new v71(f69Var);
        this.e = new io(f69Var, 0L, 250L, m93.f);
        d(0, d69Var.b, d69Var.c);
        c(xo6.M0(d69Var.a, null));
    }

    public final void a() {
        float f = this.e.f(false, 1.0f);
        if (f != 1.0f) {
            RectF rectF = this.g;
            float f2 = rectF.left;
            RectF rectF2 = this.f;
            float V1 = cn.V1(f2, rectF2.left, f);
            RectF rectF3 = this.d;
            rectF3.left = V1;
            rectF3.right = cn.V1(rectF.right, rectF2.right, f);
            return;
        }
        this.n = false;
        if (this.o) {
            this.p = true;
        }
    }

    public final float b() {
        boolean z = this.o;
        io ioVar = this.e;
        if (z) {
            return 1.0f - ioVar.f(false, 1.0f);
        }
        if (!this.n) {
            return 1.0f;
        }
        return ioVar.f(false, 1.0f);
    }

    public final void c(String str) {
        z4c z4cVar = new z4c(str, 11.0f, cn.o());
        z4cVar.l(3);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        z4cVar.a();
        this.l = z4cVar;
    }

    public final void d(int i, int i2, int i3) {
        Drawable drawable;
        Drawable drawable2 = null;
        f69 f69Var = this.y;
        if (i != 0) {
            vj9 vj9Var = new vj9(i, cn.M(56.0f), cn.M(56.0f), false, null);
            vj9Var.N(f69Var);
            vj9Var.start();
            this.k = vj9Var;
        } else {
            this.k = null;
        }
        if (i2 != 0) {
            drawable = f69Var.getResources().getDrawable(i2).mutate();
        } else {
            drawable = null;
        }
        this.i = drawable;
        if (i3 != 0) {
            drawable2 = f69Var.getResources().getDrawable(i3).mutate();
        }
        this.j = drawable2;
        vj9 vj9Var2 = this.k;
        Rect rect = this.h;
        if (vj9Var2 != null) {
            vj9Var2.setBounds(rect);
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

    public c69(f69 f69Var) {
        this.y = f69Var;
        this.b = new v71(f69Var);
        this.e = new io(f69Var, 0L, 250L, m93.f);
    }
}
