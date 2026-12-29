package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.io.File;
import org.telegram.messenger.Utilities;
public abstract class py9 extends FrameLayout {
    public ValueAnimator H;
    public float I;
    public final oy9 a;
    public final File b;
    public long c;
    public long d;
    public final Paint e;
    public final Paint f;
    public final my9 h;
    public mq0 n;
    public kd1 r;
    public float s;
    public uz9 w;
    public ValueAnimator x;
    public boolean y;

    public py9(Context context) {
        super(context);
        this.c = -1L;
        this.d = -1L;
        this.e = new Paint(1);
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new my9(this, (byte) 0);
        this.s = 1.0f;
        this.y = false;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        this.b = fib.w(t9f.w0, "mp4");
        oy9 oy9Var = new oy9(this, context);
        this.a = oy9Var;
        oy9Var.setScaleX(0.0f);
        oy9Var.setScaleY(0.0f);
        addView(oy9Var);
        oy9Var.setDelegate(new ny9(this));
        oy9Var.initTexture();
        setWillNotDraw(false);
    }

    public final void a(boolean z) {
        kd1 kd1Var = this.r;
        if (kd1Var != null) {
            kd1Var.run();
            this.r = null;
        }
        nm.r(this.h);
        this.a.destroy(true, null);
        try {
            this.b.delete();
        } catch (Exception unused) {
        }
        if (z) {
            if (getParent() instanceof ViewGroup) {
                ((ViewGroup) getParent()).removeView(this);
                return;
            }
            return;
        }
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.I, 1.0f);
        this.H = ofFloat;
        ofFloat.addUpdateListener(new h09(this, (byte) 20));
        this.H.addListener(new by8(this, (byte) 13));
        this.H.setInterpolator(i63.h);
        this.H.setDuration(280L);
        this.H.start();
    }

    public final long b() {
        if (this.c < 0) {
            return 0L;
        }
        long j = this.d;
        if (j < 0) {
            j = System.currentTimeMillis();
        }
        return Math.min(59500L, j - this.c);
    }

    public abstract void c();

    @Override
    public final void dispatchDraw(Canvas canvas) {
        RectF rectF = nm.P;
        oy9 oy9Var = this.a;
        rectF.set(((1.0f - oy9Var.getScaleX()) * (oy9Var.getWidth() / 2.0f)) + oy9Var.getX(), ((1.0f - oy9Var.getScaleY()) * (oy9Var.getHeight() / 2.0f)) + oy9Var.getY(), (oy9Var.getX() + oy9Var.getWidth()) - ((1.0f - oy9Var.getScaleX()) * (oy9Var.getWidth() / 2.0f)), (oy9Var.getY() + oy9Var.getHeight()) - ((1.0f - oy9Var.getScaleY()) * (oy9Var.getHeight() / 2.0f)));
        int q1 = yle.q1(this.s, 536870912);
        Paint paint = this.e;
        paint.setShadowLayer(nm.M(2.0f), 0.0f, nm.M(0.66f), q1);
        paint.setAlpha((int) (this.s * 255.0f));
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), Math.min(rectF.width() / 2.0f, rectF.height() / 2.0f) - 1.0f, paint);
        super.dispatchDraw(canvas);
        uz9 uz9Var = this.w;
        if (uz9Var != null && uz9Var.getWidth() > 0 && this.w.getHeight() > 0) {
            canvas.save();
            canvas.translate(rectF.left, rectF.top);
            canvas.scale(rectF.width() / this.w.getWidth(), rectF.height() / this.w.getHeight());
            float alpha = this.w.getAlpha();
            this.w.setDraw(true);
            this.w.setAlpha(1.0f - this.s);
            this.w.draw(canvas);
            this.w.setAlpha(alpha);
            this.w.setDraw(false);
            canvas.restore();
        }
        if (this.c > 0) {
            float i = Utilities.i(((float) b()) / 59500.0f, 1.0f, 0.0f);
            Paint paint2 = this.f;
            paint2.setStrokeWidth(nm.M(3.33f));
            paint2.setColor(yle.q1(this.s, -1090519041));
            paint2.setShadowLayer(nm.M(1.0f), 0.0f, nm.M(0.33f), yle.q1(this.s, 536870912));
            rectF.inset(-nm.M(7.665f), -nm.M(7.665f));
            canvas.drawArc(rectF, -90.0f, i * 360.0f, false, paint2);
            if (this.d <= 0) {
                invalidate();
            }
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        oy9 oy9Var = this.a;
        int measuredWidth = ((i3 - i) - oy9Var.getMeasuredWidth()) - nm.M(16.0f);
        int M = nm.M(72.0f);
        oy9Var.layout(measuredWidth, M, oy9Var.getMeasuredWidth() + measuredWidth, oy9Var.getMeasuredHeight() + M);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int min = (int) (Math.min(size, size2) * 0.43f);
        this.a.measure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), View.MeasureSpec.makeMeasureSpec(min, 1073741824));
        setMeasuredDimension(size, size2);
    }
}
