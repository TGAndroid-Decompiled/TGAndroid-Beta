package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
public final class d59 {
    public byte a;
    public final t71 b;
    public final io e;
    public Drawable i;
    public Drawable j;
    public vi9 k;
    public t3c l;
    public ao6 r;
    public boolean s;
    public boolean t;
    public int u;
    public long w;
    public short x;
    public final g59 y;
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

    public d59(g59 g59Var, e59 e59Var) {
        this.y = g59Var;
        this.b = new t71(g59Var);
        this.e = new io(g59Var, 0L, 250L, k93.f);
        d(0, e59Var.b, e59Var.c);
        c(uo6.M0(e59Var.a, null));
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
        t3c t3cVar = new t3c(str, 11.0f, cn.o());
        t3cVar.l(3);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        t3cVar.a();
        this.l = t3cVar;
    }

    public final void d(int i, int i2, int i3) {
        Drawable drawable;
        Drawable drawable2 = null;
        g59 g59Var = this.y;
        if (i != 0) {
            vi9 vi9Var = new vi9(i, cn.M(56.0f), cn.M(56.0f), false, null);
            vi9Var.N(g59Var);
            vi9Var.start();
            this.k = vi9Var;
        } else {
            this.k = null;
        }
        if (i2 != 0) {
            drawable = g59Var.getResources().getDrawable(i2).mutate();
        } else {
            drawable = null;
        }
        this.i = drawable;
        if (i3 != 0) {
            drawable2 = g59Var.getResources().getDrawable(i3).mutate();
        }
        this.j = drawable2;
        vi9 vi9Var2 = this.k;
        Rect rect = this.h;
        if (vi9Var2 != null) {
            vi9Var2.setBounds(rect);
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

    public d59(g59 g59Var) {
        this.y = g59Var;
        this.b = new t71(g59Var);
        this.e = new io(g59Var, 0L, 250L, k93.f);
    }
}
