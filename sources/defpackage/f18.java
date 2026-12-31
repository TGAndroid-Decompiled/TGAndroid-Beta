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
public final class f18 extends View {
    public long H;
    public float I;
    public final int[] J;
    public final float K;
    public final e18 a;
    public final RectF b;
    private final Path c;
    public final y2b d;
    public final un e;
    public final un f;
    public final wo h;
    public final Paint n;
    public final Paint r;
    public final Drawable s;
    public final ogb w;
    public int x;
    public boolean y;

    public f18(Context context, e18 e18Var, vm0 vm0Var) {
        super(context);
        this.b = new RectF();
        this.c = new Path();
        t43 t43Var = t43.h;
        this.e = new un(320L, this, t43Var);
        this.f = new un(320L, this, t43Var);
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.J = new int[2];
        this.K = 1.0f;
        this.a = e18Var;
        u8i.a(this);
        this.s = context.getResources().getDrawable(2131232787).mutate();
        ogb ogbVar = new ogb();
        this.w = ogbVar;
        ogbVar.a = vm0Var;
        ogbVar.a();
        wo woVar = new wo(false, true, true);
        this.h = woVar;
        woVar.u(-9866632);
        woVar.w(pm.M(9.0f));
        woVar.setCallback(this);
        woVar.x(pm.r1("fonts/num.otf"));
        woVar.K = true;
        paint.setColor(-14670806);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        fn2 fn2Var = new fn2(2131232787, 0);
        fn2Var.L = 1.8f;
        fn2Var.M = 1.8f;
        setCount(0);
        this.d = new y2b(1, 50);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        float M = pm.M(38.0f);
        float e = this.e.e(this.y);
        if (this.x > 0) {
            z = true;
        } else {
            z = false;
        }
        float e2 = this.f.e(z);
        RectF rectF = this.b;
        rectF.set((getWidth() - M) / 2.0f, (getHeight() - M) / 2.0f, (getWidth() + M) / 2.0f, (getHeight() + M) / 2.0f);
        int f = en2.f(e, -14670806, -548067);
        Paint paint = this.n;
        paint.setColor(f);
        ogb ogbVar = this.w;
        ogbVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        ogbVar.g.setColor(f);
        ogbVar.invalidateSelf();
        ogbVar.draw(canvas);
        int M2 = pm.M(20.0f);
        Drawable drawable = this.s;
        drawable.setBounds((getWidth() - M2) / 2, (getHeight() - M2) / 2, (getWidth() + M2) / 2, (getHeight() + M2) / 2);
        drawable.draw(canvas);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
        canvas.clipPath(this.c);
        float V1 = pm.V1(5.0f, 15.0f, e);
        y2b y2bVar = this.d;
        y2bVar.h = V1;
        y2bVar.g(rectF);
        y2bVar.d();
        y2bVar.b(canvas, -1, pm.V1(0.5f, 1.0f, e));
        invalidate();
        canvas.restore();
        if (e2 > 0.0f) {
            wo woVar = this.h;
            float max = Math.max(pm.M(12.0f), woVar.c() + pm.M(6.0f));
            float i = woVar.i() * this.K * e2;
            canvas.save();
            RectF rectF2 = pm.P;
            rectF2.set(getWidth() - max, 0.0f, getWidth(), pm.M(13.0f));
            canvas.scale(i, i, rectF2.centerX(), rectF2.centerY());
            rectF2.inset(-pm.M(2.0f), -pm.M(2.0f));
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, this.r);
            rectF2.set(getWidth() - max, 0.0f, getWidth(), pm.M(13.0f));
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint);
            canvas.translate(((max - woVar.c()) / 2.0f) + rectF2.left, pm.M(6.33f));
            woVar.u(en2.f(e, -9866632, -1));
            woVar.draw(canvas);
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
        wo woVar = this.h;
        if (i > 50000) {
            woVar.t(pm.p0(i, 0), true, true);
        } else {
            woVar.t(rf6.E(i, ','), true, true);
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
