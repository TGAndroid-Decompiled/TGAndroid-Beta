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
public final class a08 extends View {
    public long E;
    public float F;
    public final int[] G;
    public final float H;
    public final zz7 a;
    public final RectF b;
    private final Path c;
    public final q5b d;
    public final um e;
    public final um f;
    public final un h;
    public final Paint n;
    public final Paint r;
    public final Drawable s;
    public final pjb w;
    public int x;
    public boolean y;

    public a08(Context context, zz7 zz7Var, am0 am0Var) {
        super(context);
        this.b = new RectF();
        this.c = new Path();
        k63 k63Var = k63.h;
        this.e = new um(320L, this, k63Var);
        this.f = new um(320L, this, k63Var);
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.G = new int[2];
        this.H = 1.0f;
        this.a = zz7Var;
        d5f.a(this);
        this.s = context.getResources().getDrawable(2131232775).mutate();
        pjb pjbVar = new pjb();
        this.w = pjbVar;
        pjbVar.a = am0Var;
        pjbVar.a();
        un unVar = new un(false, true, true);
        this.h = unVar;
        unVar.u(-9866632);
        unVar.w(pl.M(9.0f));
        unVar.setCallback(this);
        unVar.x(pl.p1("fonts/num.otf"));
        unVar.K = true;
        paint.setColor(-14670806);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        no2 no2Var = new no2(2131232775, 0);
        no2Var.I = 1.8f;
        no2Var.J = 1.8f;
        setCount(0);
        this.d = new q5b(1, 50);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        float M = pl.M(38.0f);
        float d = this.e.d(this.y);
        if (this.x > 0) {
            z = true;
        } else {
            z = false;
        }
        float d2 = this.f.d(z);
        RectF rectF = this.b;
        rectF.set((getWidth() - M) / 2.0f, (getHeight() - M) / 2.0f, (getWidth() + M) / 2.0f, (getHeight() + M) / 2.0f);
        int f = mo2.f(d, -14670806, -548067);
        Paint paint = this.n;
        paint.setColor(f);
        pjb pjbVar = this.w;
        pjbVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        pjbVar.g.setColor(f);
        pjbVar.invalidateSelf();
        pjbVar.draw(canvas);
        int M2 = pl.M(20.0f);
        Drawable drawable = this.s;
        drawable.setBounds((getWidth() - M2) / 2, (getHeight() - M2) / 2, (getWidth() + M2) / 2, (getHeight() + M2) / 2);
        drawable.draw(canvas);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
        canvas.clipPath(this.c);
        float T1 = pl.T1(5.0f, 15.0f, d);
        q5b q5bVar = this.d;
        q5bVar.h = T1;
        q5bVar.g(rectF);
        q5bVar.d();
        q5bVar.b(canvas, -1, pl.T1(0.5f, 1.0f, d));
        invalidate();
        canvas.restore();
        if (d2 > 0.0f) {
            un unVar = this.h;
            float max = Math.max(pl.M(12.0f), unVar.c() + pl.M(6.0f));
            float i = unVar.i() * this.H * d2;
            canvas.save();
            RectF rectF2 = pl.P;
            rectF2.set(getWidth() - max, 0.0f, getWidth(), pl.M(13.0f));
            canvas.scale(i, i, rectF2.centerX(), rectF2.centerY());
            rectF2.inset(-pl.M(2.0f), -pl.M(2.0f));
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, this.r);
            rectF2.set(getWidth() - max, 0.0f, getWidth(), pl.M(13.0f));
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint);
            canvas.translate(((max - unVar.c()) / 2.0f) + rectF2.left, pl.M(6.33f));
            unVar.u(mo2.f(d, -9866632, -1));
            unVar.draw(canvas);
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
        un unVar = this.h;
        if (i > 50000) {
            unVar.t(pl.p0(i, 0), true, true);
        } else {
            unVar.t(qf6.E(i, ','), true, true);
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
