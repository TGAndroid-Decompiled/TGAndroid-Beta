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
public final class r38 extends View {
    public long E;
    public float F;
    public final int[] G;
    public final float H;
    public final q38 a;
    public final RectF b;
    private final Path c;
    public final x9b d;
    public final gn e;
    public final gn f;
    public final io h;
    public final Paint n;
    public final Paint r;
    public final Drawable s;
    public final znb w;
    public int x;
    public boolean y;

    public r38(Context context, q38 q38Var, km0 km0Var) {
        super(context);
        this.b = new RectF();
        this.c = new Path();
        f73 f73Var = f73.h;
        this.e = new gn(320L, this, f73Var);
        this.f = new gn(320L, this, f73Var);
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.G = new int[2];
        this.H = 1.0f;
        this.a = q38Var;
        v9f.a(this);
        this.s = context.getResources().getDrawable(2131232782).mutate();
        znb znbVar = new znb();
        this.w = znbVar;
        znbVar.a = km0Var;
        znbVar.a();
        io ioVar = new io(false, true, true);
        this.h = ioVar;
        ioVar.u(-9866632);
        ioVar.w(bm.M(9.0f));
        ioVar.setCallback(this);
        ioVar.x(bm.q1("fonts/num.otf"));
        ioVar.K = true;
        paint.setColor(-14670806);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        ip2 ip2Var = new ip2(2131232782, 0);
        ip2Var.I = 1.8f;
        ip2Var.J = 1.8f;
        setCount(0);
        this.d = new x9b(1, 50);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        float M = bm.M(38.0f);
        float d = this.e.d(this.y);
        if (this.x > 0) {
            z = true;
        } else {
            z = false;
        }
        float d2 = this.f.d(z);
        RectF rectF = this.b;
        rectF.set((getWidth() - M) / 2.0f, (getHeight() - M) / 2.0f, (getWidth() + M) / 2.0f, (getHeight() + M) / 2.0f);
        int f = hp2.f(d, -14670806, -548067);
        Paint paint = this.n;
        paint.setColor(f);
        znb znbVar = this.w;
        znbVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        znbVar.g.setColor(f);
        znbVar.invalidateSelf();
        znbVar.draw(canvas);
        int M2 = bm.M(20.0f);
        Drawable drawable = this.s;
        drawable.setBounds((getWidth() - M2) / 2, (getHeight() - M2) / 2, (getWidth() + M2) / 2, (getHeight() + M2) / 2);
        drawable.draw(canvas);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
        canvas.clipPath(this.c);
        float U1 = bm.U1(5.0f, 15.0f, d);
        x9b x9bVar = this.d;
        x9bVar.h = U1;
        x9bVar.g(rectF);
        x9bVar.d();
        x9bVar.b(canvas, -1, bm.U1(0.5f, 1.0f, d));
        invalidate();
        canvas.restore();
        if (d2 > 0.0f) {
            io ioVar = this.h;
            float max = Math.max(bm.M(12.0f), ioVar.c() + bm.M(6.0f));
            float i = ioVar.i() * this.H * d2;
            canvas.save();
            RectF rectF2 = bm.P;
            rectF2.set(getWidth() - max, 0.0f, getWidth(), bm.M(13.0f));
            canvas.scale(i, i, rectF2.centerX(), rectF2.centerY());
            rectF2.inset(-bm.M(2.0f), -bm.M(2.0f));
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, this.r);
            rectF2.set(getWidth() - max, 0.0f, getWidth(), bm.M(13.0f));
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint);
            canvas.translate(((max - ioVar.c()) / 2.0f) + rectF2.left, bm.M(6.33f));
            ioVar.u(hp2.f(d, -9866632, -1));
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
            ioVar.t(bm.p0(i, 0), true, true);
        } else {
            ioVar.t(ki6.E(i, ','), true, true);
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
