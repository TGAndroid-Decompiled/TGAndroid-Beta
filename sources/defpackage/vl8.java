package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class vl8 {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Drawable d;
    public final Drawable e;
    public final ColorDrawable f;
    public final fq g = new fq((byte) 1);
    public final RectF h = new RectF();
    public final RectF i = new RectF();
    public final RectF j = new RectF();
    public final RectF k = new RectF();
    public final Paint l = new Paint();
    public final Drawable m;
    public final Drawable n;
    public final Drawable o;
    public final Drawable p;
    public final Drawable q;
    public final Drawable r;
    public final Drawable s;
    public final bi9 t;
    public final bi9 u;

    public vl8(Context context) {
        this.m = context.getDrawable(2131231769);
        this.o = context.getDrawable(2131231755);
        this.n = context.getDrawable(2131231766);
        Drawable drawable = context.getDrawable(2131231756);
        this.p = drawable;
        drawable.setColorFilter(new PorterDuffColorFilter(-53704, PorterDuff.Mode.MULTIPLY));
        this.q = context.getDrawable(2131231761);
        this.r = context.getDrawable(2131231908);
        this.s = context.getDrawable(2131232122);
        this.u = new bi9(2131624106, cm.M(28.0f), cm.M(28.0f), true, null);
        bi9 bi9Var = new bi9(2131624106, cm.M(28.0f), cm.M(28.0f), true, null);
        this.t = bi9Var;
        bi9Var.J(20, false, true);
        bi9Var.stop();
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(1442840575);
        Paint paint2 = new Paint(1);
        this.b = paint2;
        paint2.setColor(-1);
        int o = lq2.o(-16777216, 102);
        this.d = context.getDrawable(2131232753);
        this.e = context.getDrawable(2131232752);
        Paint paint3 = new Paint();
        this.c = paint3;
        paint3.setColor(o);
        this.f = new ColorDrawable(lq2.f(0.1f, -16777216, -1));
    }

    public final void a(boolean z, boolean z2) {
        int i;
        int i2 = 20;
        bi9 bi9Var = this.u;
        if (!z2) {
            if (z) {
                i = 20;
            } else {
                i = 0;
            }
            bi9Var.J(i, false, false);
            if (!z) {
                i2 = 0;
            }
            bi9Var.L(i2);
        } else if (z) {
            if (bi9Var.e0 > 20) {
                bi9Var.J(0, false, false);
            }
            bi9Var.L(20);
            bi9Var.start();
        } else {
            int i3 = bi9Var.e0;
            if (i3 != 0 && i3 < 43) {
                bi9Var.L(43);
                bi9Var.start();
            }
        }
    }
}
