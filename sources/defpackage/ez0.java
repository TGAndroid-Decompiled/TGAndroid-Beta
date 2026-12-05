package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
public final class ez0 {
    public final RectF a = new RectF();
    public final fz0 b;
    public final wy0 c;
    public final uy0 d;
    public final Paint e;
    public final Matrix f;
    public final float[] g;
    public final float[] h;
    public float i;
    public ValueAnimator j;
    public final u51 k;
    public final Paint l;
    public final RectF m;
    private final Path n;
    public final Paint o;
    public final RadialGradient p;
    public final Matrix q;
    public final Paint r;

    public ez0(fz0 fz0Var, wy0 wy0Var, uy0 uy0Var) {
        Paint paint = new Paint(1);
        this.e = paint;
        this.f = new Matrix();
        this.g = new float[8];
        this.h = new float[8];
        this.i = 0.0f;
        this.l = new Paint(1);
        this.m = new RectF();
        this.n = new Path();
        this.o = new Paint(3);
        this.p = new RadialGradient(0.0f, 0.0f, 255.0f, new int[]{0, 805306368}, new float[]{0.5f, 1.0f}, Shader.TileMode.CLAMP);
        this.q = new Matrix();
        this.r = new Paint(1);
        this.b = fz0Var;
        this.c = wy0Var;
        this.d = uy0Var;
        this.k = new u51(fz0Var);
        paint.setColor(wy0Var.r);
    }

    public final void a(float f) {
        ValueAnimator valueAnimator = this.j;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.i, f);
        this.j = ofFloat;
        ofFloat.addUpdateListener(new g0(this, (byte) 22));
        this.j.addListener(new u7(this, f, (byte) 2));
        int i = (Math.abs(f) > 0.1f ? 1 : (Math.abs(f) == 0.1f ? 0 : -1));
        ValueAnimator valueAnimator2 = this.j;
        if (i < 0) {
            pl.n(valueAnimator2, 285.0d, 20.0d);
        } else {
            valueAnimator2.setInterpolator(j63.h);
        }
        this.j.start();
    }

    public final void b(Canvas canvas, RectF rectF, boolean z, float f, float f2, float f3) {
        float i = Utilities.i(1.0f - ((Math.abs(this.i) - 0.3f) / 0.7f), 1.0f, 0.0f) * f;
        if (i <= 0.0f) {
            return;
        }
        float f4 = f2 * 1.0f;
        float T1 = pl.T1(1.0f, 1.3f, f4);
        float currentActionBarHeight = ((a.getCurrentActionBarHeight() + pl.m) - pl.M(50.0f)) * 0.0f;
        canvas.save();
        canvas.rotate(this.i * 20.0f, (pl.M(50.0f) * this.i) + rectF.centerX(), rectF.bottom + pl.M(350.0f));
        float a = this.k.a(0.01f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        float W1 = pl.W1(f2, pl.M(18.0f), pl.M(18.0f));
        Paint paint = this.e;
        Paint paint2 = this.l;
        if (z) {
            paint2.setColor(0);
            paint2.setShadowLayer(pl.M(30.0f), 0.0f, pl.M(10.0f), lvb.p1(f2 * i * 1.0f, 536870912));
            canvas.drawRoundRect(rectF, W1, W1, paint2);
            paint.setAlpha((int) (i * 255.0f));
            canvas.drawRoundRect(rectF, W1, W1, paint);
            canvas.restore();
            return;
        }
        this.n.rewind();
        this.n.addRoundRect(rectF, W1, W1, Path.Direction.CW);
        canvas.save();
        paint2.setColor(0);
        paint2.setShadowLayer(pl.M(30.0f), 0.0f, pl.M(10.0f), lvb.p1(i * f2 * 1.0f, 536870912));
        canvas.drawPath(this.n, paint2);
        canvas.clipPath(this.n);
        float f5 = i * 255.0f * f2;
        int i2 = (int) f5;
        paint.setAlpha(i2);
        canvas.drawRoundRect(rectF, W1, W1, paint);
        canvas.save();
        canvas.translate(rectF.left, zt2.h(pl.M(50.0f), T1, rectF.top, currentActionBarHeight));
        canvas.scale(1.0f, pl.T1(1.0f, 1.25f, f4));
        wy0 wy0Var = this.c;
        if (wy0Var != null && wy0Var.m != null) {
            float width = rectF.width() / wy0Var.m.getWidth();
            canvas.scale(width, width);
            Paint paint3 = this.o;
            paint3.setAlpha(i2);
            canvas.drawBitmap(wy0Var.m, 0.0f, 0.0f, paint3);
        }
        canvas.restore();
        canvas.save();
        Paint paint4 = this.r;
        paint4.setAlpha((int) (f5 * 1.0f));
        Matrix matrix = this.q;
        matrix.reset();
        float height = rectF.height() / 255.0f;
        matrix.postScale(height, height);
        matrix.postTranslate(rectF.centerX(), rectF.top);
        RadialGradient radialGradient = this.p;
        radialGradient.setLocalMatrix(matrix);
        paint4.setShader(radialGradient);
        canvas.drawRect(rectF, paint4);
        canvas.restore();
        RectF rectF2 = this.m;
        rectF2.set(rectF);
        rectF2.bottom = Math.min(rectF.height(), pl.M(50.0f)) + rectF2.top;
        rectF2.offset(0.0f, currentActionBarHeight);
        uy0 uy0Var = this.d;
        uy0Var.w = f2;
        canvas.scale(1.0f, T1, rectF2.centerX(), rectF2.top);
        uy0Var.a(W1, i * i, f3, canvas, rectF2);
        canvas.restore();
        canvas.restore();
    }
}
