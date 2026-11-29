package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
public final class mr8 {
    public byte a;
    public final v51 b;
    public final mn e;
    public Drawable i;
    public Drawable j;
    public q49 k;
    public qnb l;
    public uc6 r;
    public boolean s;
    public boolean t;
    public int u;
    public long w;
    public short x;
    public final pr8 y;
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

    public mr8(pr8 pr8Var, nr8 nr8Var) {
        this.y = pr8Var;
        this.b = new v51(pr8Var);
        this.e = new mn(pr8Var, 0L, 250L, r53.f);
        d(0, nr8Var.b, nr8Var.c);
        c(nd6.M0(nr8Var.a, null));
    }

    public final void a() {
        float e = this.e.e(false, 1.0f);
        if (e != 1.0f) {
            RectF rectF = this.g;
            float f = rectF.left;
            RectF rectF2 = this.f;
            float R1 = hm.R1(f, rectF2.left, e);
            RectF rectF3 = this.d;
            rectF3.left = R1;
            rectF3.right = hm.R1(rectF.right, rectF2.right, e);
            return;
        }
        this.n = false;
        if (this.o) {
            this.p = true;
        }
    }

    public final float b() {
        boolean z = this.o;
        mn mnVar = this.e;
        if (z) {
            return 1.0f - mnVar.e(false, 1.0f);
        }
        if (!this.n) {
            return 1.0f;
        }
        return mnVar.e(false, 1.0f);
    }

    public final void c(String str) {
        qnb qnbVar = new qnb(str, 11.0f, hm.o());
        qnbVar.l(3);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        qnbVar.a();
        this.l = qnbVar;
    }

    public final void d(int i, int i2, int i3) {
        Drawable drawable;
        Drawable drawable2 = null;
        pr8 pr8Var = this.y;
        if (i != 0) {
            q49 q49Var = new q49(i, hm.L(56.0f), hm.L(56.0f), false, null);
            q49Var.M(pr8Var);
            q49Var.start();
            this.k = q49Var;
        } else {
            this.k = null;
        }
        if (i2 != 0) {
            drawable = pr8Var.getResources().getDrawable(i2).mutate();
        } else {
            drawable = null;
        }
        this.i = drawable;
        if (i3 != 0) {
            drawable2 = pr8Var.getResources().getDrawable(i3).mutate();
        }
        this.j = drawable2;
        q49 q49Var2 = this.k;
        Rect rect = this.h;
        if (q49Var2 != null) {
            q49Var2.setBounds(rect);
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

    public mr8(pr8 pr8Var) {
        this.y = pr8Var;
        this.b = new v51(pr8Var);
        this.e = new mn(pr8Var, 0L, 250L, r53.f);
    }
}
