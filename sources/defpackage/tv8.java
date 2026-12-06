package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
public final class tv8 {
    public byte a;
    public final z51 b;
    public final zm e;
    public Drawable i;
    public Drawable j;
    public d99 k;
    public hsb l;
    public lf6 r;
    public boolean s;
    public boolean t;
    public int u;
    public long w;
    public short x;
    public final wv8 y;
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

    public tv8(wv8 wv8Var, uv8 uv8Var) {
        this.y = wv8Var;
        this.b = new z51(wv8Var);
        this.e = new zm(wv8Var, 0L, 250L, n63.f);
        d(0, uv8Var.b, uv8Var.c);
        c(fg6.M0(uv8Var.a, null));
    }

    public final void a() {
        float e = this.e.e(false, 1.0f);
        if (e != 1.0f) {
            RectF rectF = this.g;
            float f = rectF.left;
            RectF rectF2 = this.f;
            float T1 = ul.T1(f, rectF2.left, e);
            RectF rectF3 = this.d;
            rectF3.left = T1;
            rectF3.right = ul.T1(rectF.right, rectF2.right, e);
            return;
        }
        this.n = false;
        if (this.o) {
            this.p = true;
        }
    }

    public final float b() {
        boolean z = this.o;
        zm zmVar = this.e;
        if (z) {
            return 1.0f - zmVar.e(false, 1.0f);
        }
        if (!this.n) {
            return 1.0f;
        }
        return zmVar.e(false, 1.0f);
    }

    public final void c(String str) {
        hsb hsbVar = new hsb(str, 11.0f, ul.o());
        hsbVar.l(3);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        hsbVar.a();
        this.l = hsbVar;
    }

    public final void d(int i, int i2, int i3) {
        Drawable drawable;
        Drawable drawable2 = null;
        wv8 wv8Var = this.y;
        if (i != 0) {
            d99 d99Var = new d99(i, ul.M(56.0f), ul.M(56.0f), false, null);
            d99Var.N(wv8Var);
            d99Var.start();
            this.k = d99Var;
        } else {
            this.k = null;
        }
        if (i2 != 0) {
            drawable = wv8Var.getResources().getDrawable(i2).mutate();
        } else {
            drawable = null;
        }
        this.i = drawable;
        if (i3 != 0) {
            drawable2 = wv8Var.getResources().getDrawable(i3).mutate();
        }
        this.j = drawable2;
        d99 d99Var2 = this.k;
        Rect rect = this.h;
        if (d99Var2 != null) {
            d99Var2.setBounds(rect);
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

    public tv8(wv8 wv8Var) {
        this.y = wv8Var;
        this.b = new z51(wv8Var);
        this.e = new zm(wv8Var, 0L, 250L, n63.f);
    }
}
