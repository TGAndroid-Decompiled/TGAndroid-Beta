package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class bd8 {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Drawable d;
    public final Drawable e;
    public final ColorDrawable f;
    public final wp g = new wp((byte) 1);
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
    public final d99 t;
    public final d99 u;

    public bd8(Context context) {
        this.m = context.getDrawable(2131231764);
        this.o = context.getDrawable(2131231750);
        this.n = context.getDrawable(2131231761);
        Drawable drawable = context.getDrawable(2131231751);
        this.p = drawable;
        drawable.setColorFilter(new PorterDuffColorFilter(-53704, PorterDuff.Mode.MULTIPLY));
        this.q = context.getDrawable(2131231756);
        this.r = context.getDrawable(2131231903);
        this.s = context.getDrawable(2131232116);
        this.u = new d99(2131624090, ul.M(28.0f), ul.M(28.0f), true, null);
        d99 d99Var = new d99(2131624090, ul.M(28.0f), ul.M(28.0f), true, null);
        this.t = d99Var;
        d99Var.J(20, false, true);
        d99Var.stop();
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(1442840575);
        Paint paint2 = new Paint(1);
        this.b = paint2;
        paint2.setColor(-1);
        int o = qo2.o(-16777216, 102);
        this.d = context.getDrawable(2131232746);
        this.e = context.getDrawable(2131232745);
        Paint paint3 = new Paint();
        this.c = paint3;
        paint3.setColor(o);
        this.f = new ColorDrawable(qo2.f(0.1f, -16777216, -1));
    }

    public final void a(boolean z, boolean z2) {
        int i;
        int i2 = 20;
        d99 d99Var = this.u;
        if (!z2) {
            if (z) {
                i = 20;
            } else {
                i = 0;
            }
            d99Var.J(i, false, false);
            if (!z) {
                i2 = 0;
            }
            d99Var.L(i2);
        } else if (z) {
            if (d99Var.b0 > 20) {
                d99Var.J(0, false, false);
            }
            d99Var.L(20);
            d99Var.start();
        } else {
            int i3 = d99Var.b0;
            if (i3 != 0 && i3 < 43) {
                d99Var.L(43);
                d99Var.start();
            }
        }
    }
}
