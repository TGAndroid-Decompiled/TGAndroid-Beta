package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class mb8 {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Drawable d;
    public final Drawable e;
    public final ColorDrawable f;
    public final qp g = new qp((byte) 1);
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
    public final l79 t;
    public final l79 u;

    public mb8(Context context) {
        this.m = context.getDrawable(2131231764);
        this.o = context.getDrawable(2131231750);
        this.n = context.getDrawable(2131231761);
        Drawable drawable = context.getDrawable(2131231751);
        this.p = drawable;
        drawable.setColorFilter(new PorterDuffColorFilter(-53704, PorterDuff.Mode.MULTIPLY));
        this.q = context.getDrawable(2131231756);
        this.r = context.getDrawable(2131231903);
        this.s = context.getDrawable(2131232116);
        this.u = new l79(2131624089, ol.M(28.0f), ol.M(28.0f), true, null);
        l79 l79Var = new l79(2131624089, ol.M(28.0f), ol.M(28.0f), true, null);
        this.t = l79Var;
        l79Var.I(20, false, true);
        l79Var.stop();
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(1442840575);
        Paint paint2 = new Paint(1);
        this.b = paint2;
        paint2.setColor(-1);
        int o = lo2.o(-16777216, 102);
        this.d = context.getDrawable(2131232742);
        this.e = context.getDrawable(2131232741);
        Paint paint3 = new Paint();
        this.c = paint3;
        paint3.setColor(o);
        this.f = new ColorDrawable(lo2.f(0.1f, -16777216, -1));
    }

    public final void a(boolean z, boolean z2) {
        int i;
        int i2 = 20;
        l79 l79Var = this.u;
        if (!z2) {
            if (z) {
                i = 20;
            } else {
                i = 0;
            }
            l79Var.I(i, false, false);
            if (!z) {
                i2 = 0;
            }
            l79Var.K(i2);
        } else if (z) {
            if (l79Var.b0 > 20) {
                l79Var.I(0, false, false);
            }
            l79Var.K(20);
            l79Var.start();
        } else {
            int i3 = l79Var.b0;
            if (i3 != 0 && i3 < 43) {
                l79Var.K(43);
                l79Var.start();
            }
        }
    }
}
