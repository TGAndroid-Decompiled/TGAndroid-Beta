package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
public final class dr8 {
    public byte a;
    public final w41 b;
    public final lm e;
    public Drawable i;
    public Drawable j;
    public j49 k;
    public enb l;
    public zb6 r;
    public boolean s;
    public boolean t;
    public int u;
    public long w;
    public short x;
    public final gr8 y;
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

    public dr8(gr8 gr8Var, er8 er8Var) {
        this.y = gr8Var;
        this.b = new w41(gr8Var);
        this.e = new lm(gr8Var, 0L, 250L, t43.f);
        d(0, er8Var.b, er8Var.c);
        c(sc6.M0(er8Var.a, null));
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
        enb enbVar = new enb(str, 11.0f, gl.o());
        enbVar.l(3);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        enbVar.a();
        this.l = enbVar;
    }

    public final void d(int i, int i2, int i3) {
        Drawable drawable;
        Drawable drawable2 = null;
        gr8 gr8Var = this.y;
        if (i != 0) {
            j49 j49Var = new j49(i, gl.M(56.0f), gl.M(56.0f), false, null);
            j49Var.M(gr8Var);
            j49Var.start();
            this.k = j49Var;
        } else {
            this.k = null;
        }
        if (i2 != 0) {
            drawable = gr8Var.getResources().getDrawable(i2).mutate();
        } else {
            drawable = null;
        }
        this.i = drawable;
        if (i3 != 0) {
            drawable2 = gr8Var.getResources().getDrawable(i3).mutate();
        }
        this.j = drawable2;
        j49 j49Var2 = this.k;
        Rect rect = this.h;
        if (j49Var2 != null) {
            j49Var2.setBounds(rect);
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

    public dr8(gr8 gr8Var) {
        this.y = gr8Var;
        this.b = new w41(gr8Var);
        this.e = new lm(gr8Var, 0L, 250L, t43.f);
    }
}
