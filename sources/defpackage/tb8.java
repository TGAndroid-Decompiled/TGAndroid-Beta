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
public final class tb8 extends View {
    public long H;
    public float I;
    public final int[] J;
    public final float K;
    public final sb8 a;
    public final RectF b;
    private final Path c;
    public final ojb d;
    public final io e;
    public final io f;
    public final jp h;
    public final Paint n;
    public final Paint r;
    public final Drawable s;
    public final sxb w;
    public int x;
    public boolean y;

    public tb8(Context context, sb8 sb8Var, bo0 bo0Var) {
        super(context);
        this.b = new RectF();
        this.c = new Path();
        m93 m93Var = m93.h;
        this.e = new io(320L, this, m93Var);
        this.f = new io(320L, this, m93Var);
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.J = new int[2];
        this.K = 1.0f;
        this.a = sb8Var;
        anf.a(this);
        this.s = context.getResources().getDrawable(2131232787).mutate();
        sxb sxbVar = new sxb();
        this.w = sxbVar;
        sxbVar.a = bo0Var;
        sxbVar.a();
        jp jpVar = new jp(false, true, true);
        this.h = jpVar;
        jpVar.u(-9866632);
        jpVar.w(cn.M(9.0f));
        jpVar.setCallback(this);
        jpVar.x(cn.r1("fonts/num.otf"));
        jpVar.K = true;
        paint.setColor(-14670806);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        pr2 pr2Var = new pr2(2131232787, 0);
        pr2Var.L = 1.8f;
        pr2Var.M = 1.8f;
        setCount(0);
        this.d = new ojb(1, 50);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        float M = cn.M(38.0f);
        float e = this.e.e(this.y);
        if (this.x > 0) {
            z = true;
        } else {
            z = false;
        }
        float e2 = this.f.e(z);
        RectF rectF = this.b;
        rectF.set((getWidth() - M) / 2.0f, (getHeight() - M) / 2.0f, (getWidth() + M) / 2.0f, (getHeight() + M) / 2.0f);
        int f = or2.f(e, -14670806, -548067);
        Paint paint = this.n;
        paint.setColor(f);
        sxb sxbVar = this.w;
        sxbVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        sxbVar.g.setColor(f);
        sxbVar.invalidateSelf();
        sxbVar.draw(canvas);
        int M2 = cn.M(20.0f);
        Drawable drawable = this.s;
        drawable.setBounds((getWidth() - M2) / 2, (getHeight() - M2) / 2, (getWidth() + M2) / 2, (getHeight() + M2) / 2);
        drawable.draw(canvas);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
        canvas.clipPath(this.c);
        float V1 = cn.V1(5.0f, 15.0f, e);
        ojb ojbVar = this.d;
        ojbVar.h = V1;
        ojbVar.g(rectF);
        ojbVar.d();
        ojbVar.b(canvas, -1, cn.V1(0.5f, 1.0f, e));
        invalidate();
        canvas.restore();
        if (e2 > 0.0f) {
            jp jpVar = this.h;
            float max = Math.max(cn.M(12.0f), jpVar.c() + cn.M(6.0f));
            float i = jpVar.i() * this.K * e2;
            canvas.save();
            RectF rectF2 = cn.P;
            rectF2.set(getWidth() - max, 0.0f, getWidth(), cn.M(13.0f));
            canvas.scale(i, i, rectF2.centerX(), rectF2.centerY());
            rectF2.inset(-cn.M(2.0f), -cn.M(2.0f));
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, this.r);
            rectF2.set(getWidth() - max, 0.0f, getWidth(), cn.M(13.0f));
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint);
            canvas.translate(((max - jpVar.c()) / 2.0f) + rectF2.left, cn.M(6.33f));
            jpVar.u(or2.f(e, -9866632, -1));
            jpVar.draw(canvas);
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
        jp jpVar = this.h;
        if (i > 50000) {
            jpVar.t(cn.p0(i, 0), true, true);
        } else {
            jpVar.t(xo6.E(i, ','), true, true);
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
