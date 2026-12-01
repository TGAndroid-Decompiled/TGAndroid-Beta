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
public abstract class jt9 extends FrameLayout {
    public ValueAnimator E;
    public float F;
    public final it9 a;
    public final File b;
    public long c;
    public long d;
    public final Paint e;
    public final Paint f;
    public final gt9 h;
    public bp0 n;
    public ic1 r;
    public float s;
    public iu9 w;
    public ValueAnimator x;
    public boolean y;

    public jt9(Context context) {
        super(context);
        this.c = -1L;
        this.d = -1L;
        this.e = new Paint(1);
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new gt9(this, (byte) 0);
        this.s = 1.0f;
        this.y = false;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        this.b = cdb.w(bgc.t0, "mp4");
        it9 it9Var = new it9(this, context);
        this.a = it9Var;
        it9Var.setScaleX(0.0f);
        it9Var.setScaleY(0.0f);
        addView(it9Var);
        it9Var.setDelegate(new ht9(this));
        it9Var.initTexture();
        setWillNotDraw(false);
    }

    public final void a(boolean z) {
        ic1 ic1Var = this.r;
        if (ic1Var != null) {
            ic1Var.run();
            this.r = null;
        }
        gl.r(this.h);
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
        ValueAnimator valueAnimator = this.E;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.F, 1.0f);
        this.E = ofFloat;
        ofFloat.addUpdateListener(new w79(this, (byte) 10));
        this.E.addListener(new ya9(this, (byte) 2));
        this.E.setInterpolator(q53.h);
        this.E.setDuration(280L);
        this.E.start();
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
        RectF rectF = gl.P;
        it9 it9Var = this.a;
        rectF.set(((1.0f - it9Var.getScaleX()) * (it9Var.getWidth() / 2.0f)) + it9Var.getX(), ((1.0f - it9Var.getScaleY()) * (it9Var.getHeight() / 2.0f)) + it9Var.getY(), (it9Var.getX() + it9Var.getWidth()) - ((1.0f - it9Var.getScaleX()) * (it9Var.getWidth() / 2.0f)), (it9Var.getY() + it9Var.getHeight()) - ((1.0f - it9Var.getScaleY()) * (it9Var.getHeight() / 2.0f)));
        int p1 = ctb.p1(this.s, 536870912);
        Paint paint = this.e;
        paint.setShadowLayer(gl.M(2.0f), 0.0f, gl.M(0.66f), p1);
        paint.setAlpha((int) (this.s * 255.0f));
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), Math.min(rectF.width() / 2.0f, rectF.height() / 2.0f) - 1.0f, paint);
        super.dispatchDraw(canvas);
        iu9 iu9Var = this.w;
        if (iu9Var != null && iu9Var.getWidth() > 0 && this.w.getHeight() > 0) {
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
            paint2.setStrokeWidth(gl.M(3.33f));
            paint2.setColor(ctb.p1(this.s, -1090519041));
            paint2.setShadowLayer(gl.M(1.0f), 0.0f, gl.M(0.33f), ctb.p1(this.s, 536870912));
            rectF.inset(-gl.M(7.665f), -gl.M(7.665f));
            canvas.drawArc(rectF, -90.0f, i * 360.0f, false, paint2);
            if (this.d <= 0) {
                invalidate();
            }
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        it9 it9Var = this.a;
        int measuredWidth = ((i3 - i) - it9Var.getMeasuredWidth()) - gl.M(16.0f);
        int M = gl.M(72.0f);
        it9Var.layout(measuredWidth, M, it9Var.getMeasuredWidth() + measuredWidth, it9Var.getMeasuredHeight() + M);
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
