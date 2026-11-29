package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class jx7 extends View {
    public long E;
    public float F;
    public final int[] G;
    public final float H;
    public final ix7 a;
    public final RectF b;
    private final Path c;
    public final s2b d;
    public final mn e;
    public final mn f;
    public final io h;
    public final Paint n;
    public final Paint r;
    public final Drawable s;
    public final tgb w;
    public int x;
    public boolean y;

    public jx7(Context context, ix7 ix7Var, cm0 cm0Var) {
        super(context);
        this.b = new RectF();
        this.c = new Path();
        r53 r53Var = r53.h;
        this.e = new mn(320L, this, r53Var);
        this.f = new mn(320L, this, r53Var);
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.G = new int[2];
        this.H = 1.0f;
        this.a = ix7Var;
        s1f.a(this);
        this.s = context.getResources().getDrawable(2131232772).mutate();
        tgb tgbVar = new tgb();
        this.w = tgbVar;
        tgbVar.a = cm0Var;
        tgbVar.a();
        io ioVar = new io(false, true, true);
        this.h = ioVar;
        ioVar.u(-9866632);
        ioVar.w(hm.L(9.0f));
        ioVar.setCallback(this);
        ioVar.x(hm.n1("fonts/num.otf"));
        ioVar.K = true;
        paint.setColor(-14670806);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        do2 do2Var = new do2(2131232772, 0);
        do2Var.I = 1.8f;
        do2Var.J = 1.8f;
        setCount(0);
        this.d = new s2b(1, 50);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        float L = hm.L(38.0f);
        float d = this.e.d(this.y);
        if (this.x > 0) {
            z = true;
        } else {
            z = false;
        }
        float d2 = this.f.d(z);
        RectF rectF = this.b;
        rectF.set((getWidth() - L) / 2.0f, (getHeight() - L) / 2.0f, (getWidth() + L) / 2.0f, (getHeight() + L) / 2.0f);
        int f = co2.f(d, -14670806, -548067);
        Paint paint = this.n;
        paint.setColor(f);
        tgb tgbVar = this.w;
        tgbVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        tgbVar.g.setColor(f);
        tgbVar.invalidateSelf();
        tgbVar.draw(canvas);
        int L2 = hm.L(20.0f);
        Drawable drawable = this.s;
        drawable.setBounds((getWidth() - L2) / 2, (getHeight() - L2) / 2, (getWidth() + L2) / 2, (getHeight() + L2) / 2);
        drawable.draw(canvas);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
        canvas.clipPath(this.c);
        float R1 = hm.R1(5.0f, 15.0f, d);
        s2b s2bVar = this.d;
        s2bVar.h = R1;
        s2bVar.g(rectF);
        s2bVar.d();
        s2bVar.b(canvas, -1, hm.R1(0.5f, 1.0f, d));
        invalidate();
        canvas.restore();
        if (d2 > 0.0f) {
            io ioVar = this.h;
            float max = Math.max(hm.L(12.0f), ioVar.c() + hm.L(6.0f));
            float i = ioVar.i() * this.H * d2;
            canvas.save();
            RectF rectF2 = hm.P;
            rectF2.set(getWidth() - max, 0.0f, getWidth(), hm.L(13.0f));
            canvas.scale(i, i, rectF2.centerX(), rectF2.centerY());
            rectF2.inset(-hm.L(2.0f), -hm.L(2.0f));
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, this.r);
            rectF2.set(getWidth() - max, 0.0f, getWidth(), hm.L(13.0f));
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint);
            canvas.translate(((max - ioVar.c()) / 2.0f) + rectF2.left, hm.L(6.33f));
            ioVar.u(co2.f(d, -9866632, -1));
            ioVar.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.c(this);
    }

    public void setCount(int i) {
        this.x = i;
        io ioVar = this.h;
        if (i > 50000) {
            ioVar.t(hm.o0(i, 0), true, true);
        } else {
            ioVar.t(nd6.E(i, ','), true, true);
        }
        invalidate();
        requestLayout();
    }

    public void setFilled(boolean z) {
        if (this.y == z) {
            return;
        }
        this.y = z;
        invalidate();
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.h != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
