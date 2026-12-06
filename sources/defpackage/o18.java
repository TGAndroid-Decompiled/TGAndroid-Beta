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
public final class o18 extends View {
    public long E;
    public float F;
    public final int[] G;
    public final float H;
    public final n18 a;
    public final RectF b;
    private final Path c;
    public final n7b d;
    public final zm e;
    public final zm f;
    public final zn h;
    public final Paint n;
    public final Paint r;
    public final Drawable s;
    public final klb w;
    public int x;
    public boolean y;

    public o18(Context context, n18 n18Var, em0 em0Var) {
        super(context);
        this.b = new RectF();
        this.c = new Path();
        n63 n63Var = n63.h;
        this.e = new zm(320L, this, n63Var);
        this.f = new zm(320L, this, n63Var);
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.G = new int[2];
        this.H = 1.0f;
        this.a = n18Var;
        b7f.a(this);
        this.s = context.getResources().getDrawable(2131232779).mutate();
        klb klbVar = new klb();
        this.w = klbVar;
        klbVar.a = em0Var;
        klbVar.a();
        zn znVar = new zn(false, true, true);
        this.h = znVar;
        znVar.u(-9866632);
        znVar.w(ul.M(9.0f));
        znVar.setCallback(this);
        znVar.x(ul.p1("fonts/num.otf"));
        znVar.K = true;
        paint.setColor(-14670806);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        ro2 ro2Var = new ro2(2131232779, 0);
        ro2Var.I = 1.8f;
        ro2Var.J = 1.8f;
        setCount(0);
        this.d = new n7b(1, 50);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        float M = ul.M(38.0f);
        float d = this.e.d(this.y);
        if (this.x > 0) {
            z = true;
        } else {
            z = false;
        }
        float d2 = this.f.d(z);
        RectF rectF = this.b;
        rectF.set((getWidth() - M) / 2.0f, (getHeight() - M) / 2.0f, (getWidth() + M) / 2.0f, (getHeight() + M) / 2.0f);
        int f = qo2.f(d, -14670806, -548067);
        Paint paint = this.n;
        paint.setColor(f);
        klb klbVar = this.w;
        klbVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        klbVar.g.setColor(f);
        klbVar.invalidateSelf();
        klbVar.draw(canvas);
        int M2 = ul.M(20.0f);
        Drawable drawable = this.s;
        drawable.setBounds((getWidth() - M2) / 2, (getHeight() - M2) / 2, (getWidth() + M2) / 2, (getHeight() + M2) / 2);
        drawable.draw(canvas);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
        canvas.clipPath(this.c);
        float T1 = ul.T1(5.0f, 15.0f, d);
        n7b n7bVar = this.d;
        n7bVar.h = T1;
        n7bVar.g(rectF);
        n7bVar.d();
        n7bVar.b(canvas, -1, ul.T1(0.5f, 1.0f, d));
        invalidate();
        canvas.restore();
        if (d2 > 0.0f) {
            zn znVar = this.h;
            float max = Math.max(ul.M(12.0f), znVar.c() + ul.M(6.0f));
            float i = znVar.i() * this.H * d2;
            canvas.save();
            RectF rectF2 = ul.P;
            rectF2.set(getWidth() - max, 0.0f, getWidth(), ul.M(13.0f));
            canvas.scale(i, i, rectF2.centerX(), rectF2.centerY());
            rectF2.inset(-ul.M(2.0f), -ul.M(2.0f));
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, this.r);
            rectF2.set(getWidth() - max, 0.0f, getWidth(), ul.M(13.0f));
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint);
            canvas.translate(((max - znVar.c()) / 2.0f) + rectF2.left, ul.M(6.33f));
            znVar.u(qo2.f(d, -9866632, -1));
            znVar.draw(canvas);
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
        zn znVar = this.h;
        if (i > 50000) {
            znVar.t(ul.p0(i, 0), true, true);
        } else {
            znVar.t(fg6.E(i, ','), true, true);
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
