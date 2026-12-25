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
public abstract class l5a extends FrameLayout {
    public ValueAnimator H;
    public float I;
    public final k5a a;
    public final File b;
    public long c;
    public long d;
    public final Paint e;
    public final Paint f;
    public final i5a h;
    public or0 n;
    public we1 r;
    public float s;
    public r6a w;
    public ValueAnimator x;
    public boolean y;

    public l5a(Context context) {
        super(context);
        this.c = -1L;
        this.d = -1L;
        this.e = new Paint(1);
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new i5a(this, (byte) 0);
        this.s = 1.0f;
        this.y = false;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        this.b = crb.w(yuc.w0, "mp4");
        k5a k5aVar = new k5a(this, context);
        this.a = k5aVar;
        k5aVar.setScaleX(0.0f);
        k5aVar.setScaleY(0.0f);
        addView(k5aVar);
        k5aVar.setDelegate(new j5a(this));
        k5aVar.initTexture();
        setWillNotDraw(false);
    }

    public final void a(boolean z) {
        we1 we1Var = this.r;
        if (we1Var != null) {
            we1Var.run();
            this.r = null;
        }
        cn.r(this.h);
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
        ofFloat.addUpdateListener(new j69(this, (byte) 20));
        this.H.addListener(new k49(this, (byte) 11));
        this.H.setInterpolator(k93.h);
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
        RectF rectF = cn.P;
        k5a k5aVar = this.a;
        rectF.set(((1.0f - k5aVar.getScaleX()) * (k5aVar.getWidth() / 2.0f)) + k5aVar.getX(), ((1.0f - k5aVar.getScaleY()) * (k5aVar.getHeight() / 2.0f)) + k5aVar.getY(), (k5aVar.getX() + k5aVar.getWidth()) - ((1.0f - k5aVar.getScaleX()) * (k5aVar.getWidth() / 2.0f)), (k5aVar.getY() + k5aVar.getHeight()) - ((1.0f - k5aVar.getScaleY()) * (k5aVar.getHeight() / 2.0f)));
        int q1 = d7c.q1(this.s, 536870912);
        Paint paint = this.e;
        paint.setShadowLayer(cn.M(2.0f), 0.0f, cn.M(0.66f), q1);
        paint.setAlpha((int) (this.s * 255.0f));
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), Math.min(rectF.width() / 2.0f, rectF.height() / 2.0f) - 1.0f, paint);
        super.dispatchDraw(canvas);
        r6a r6aVar = this.w;
        if (r6aVar != null && r6aVar.getWidth() > 0 && this.w.getHeight() > 0) {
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
            paint2.setStrokeWidth(cn.M(3.33f));
            paint2.setColor(d7c.q1(this.s, -1090519041));
            paint2.setShadowLayer(cn.M(1.0f), 0.0f, cn.M(0.33f), d7c.q1(this.s, 536870912));
            rectF.inset(-cn.M(7.665f), -cn.M(7.665f));
            canvas.drawArc(rectF, -90.0f, i * 360.0f, false, paint2);
            if (this.d <= 0) {
                invalidate();
            }
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        k5a k5aVar = this.a;
        int measuredWidth = ((i3 - i) - k5aVar.getMeasuredWidth()) - cn.M(16.0f);
        int M = cn.M(72.0f);
        k5aVar.layout(measuredWidth, M, k5aVar.getMeasuredWidth() + measuredWidth, k5aVar.getMeasuredHeight() + M);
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
