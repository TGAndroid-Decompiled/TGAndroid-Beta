package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class hm8 {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Drawable d;
    public final Drawable e;
    public final ColorDrawable f;
    public final fr g = new fr((byte) 1);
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
    public final vi9 t;
    public final vi9 u;

    public hm8(Context context) {
        this.m = context.getDrawable(2131231770);
        this.o = context.getDrawable(2131231756);
        this.n = context.getDrawable(2131231767);
        Drawable drawable = context.getDrawable(2131231757);
        this.p = drawable;
        drawable.setColorFilter(new PorterDuffColorFilter(-53704, PorterDuff.Mode.MULTIPLY));
        this.q = context.getDrawable(2131231762);
        this.r = context.getDrawable(2131231909);
        this.s = context.getDrawable(2131232123);
        this.u = new vi9(2131624107, cn.M(28.0f), cn.M(28.0f), true, null);
        vi9 vi9Var = new vi9(2131624107, cn.M(28.0f), cn.M(28.0f), true, null);
        this.t = vi9Var;
        vi9Var.J(20, false, true);
        vi9Var.stop();
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(1442840575);
        Paint paint2 = new Paint(1);
        this.b = paint2;
        paint2.setColor(-1);
        int p = mr2.p(-16777216, 102);
        this.d = context.getDrawable(2131232754);
        this.e = context.getDrawable(2131232753);
        Paint paint3 = new Paint();
        this.c = paint3;
        paint3.setColor(p);
        this.f = new ColorDrawable(mr2.f(0.1f, -16777216, -1));
    }

    public final void a(boolean z, boolean z2) {
        int i;
        int i2 = 20;
        vi9 vi9Var = this.u;
        if (!z2) {
            if (z) {
                i = 20;
            } else {
                i = 0;
            }
            vi9Var.J(i, false, false);
            if (!z) {
                i2 = 0;
            }
            vi9Var.L(i2);
        } else if (z) {
            if (vi9Var.e0 > 20) {
                vi9Var.J(0, false, false);
            }
            vi9Var.L(20);
            vi9Var.start();
        } else {
            int i3 = vi9Var.e0;
            if (i3 != 0 && i3 < 43) {
                vi9Var.L(43);
                vi9Var.start();
            }
        }
    }
}
