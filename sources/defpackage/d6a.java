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
public abstract class d6a extends FrameLayout {
    public ValueAnimator H;
    public float I;
    public final c6a a;
    public final File b;
    public long c;
    public long d;
    public final Paint e;
    public final Paint f;
    public final a6a h;
    public kr0 n;
    public se1 r;
    public float s;
    public k7a w;
    public ValueAnimator x;
    public boolean y;

    public d6a(Context context) {
        super(context);
        this.c = -1L;
        this.d = -1L;
        this.e = new Paint(1);
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new a6a(this, (byte) 0);
        this.s = 1.0f;
        this.y = false;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        this.b = urb.w(mfe.w0, "mp4");
        c6a c6aVar = new c6a(this, context);
        this.a = c6aVar;
        c6aVar.setScaleX(0.0f);
        c6aVar.setScaleY(0.0f);
        addView(c6aVar);
        c6aVar.setDelegate(new b6a(this));
        c6aVar.initTexture();
        setWillNotDraw(false);
    }

    public final void a(boolean z) {
        se1 se1Var = this.r;
        if (se1Var != null) {
            se1Var.run();
            this.r = null;
        }
        an.r(this.h);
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
        ofFloat.addUpdateListener(new d79(this, (byte) 20));
        this.H.addListener(new e59(this, (byte) 12));
        this.H.setInterpolator(d93.h);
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
        RectF rectF = an.P;
        c6a c6aVar = this.a;
        rectF.set(((1.0f - c6aVar.getScaleX()) * (c6aVar.getWidth() / 2.0f)) + c6aVar.getX(), ((1.0f - c6aVar.getScaleY()) * (c6aVar.getHeight() / 2.0f)) + c6aVar.getY(), (c6aVar.getX() + c6aVar.getWidth()) - ((1.0f - c6aVar.getScaleX()) * (c6aVar.getWidth() / 2.0f)), (c6aVar.getY() + c6aVar.getHeight()) - ((1.0f - c6aVar.getScaleY()) * (c6aVar.getHeight() / 2.0f)));
        int q1 = ord.q1(this.s, 536870912);
        Paint paint = this.e;
        paint.setShadowLayer(an.M(2.0f), 0.0f, an.M(0.66f), q1);
        paint.setAlpha((int) (this.s * 255.0f));
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), Math.min(rectF.width() / 2.0f, rectF.height() / 2.0f) - 1.0f, paint);
        super.dispatchDraw(canvas);
        k7a k7aVar = this.w;
        if (k7aVar != null && k7aVar.getWidth() > 0 && this.w.getHeight() > 0) {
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
            paint2.setStrokeWidth(an.M(3.33f));
            paint2.setColor(ord.q1(this.s, -1090519041));
            paint2.setShadowLayer(an.M(1.0f), 0.0f, an.M(0.33f), ord.q1(this.s, 536870912));
            rectF.inset(-an.M(7.665f), -an.M(7.665f));
            canvas.drawArc(rectF, -90.0f, i * 360.0f, false, paint2);
            if (this.d <= 0) {
                invalidate();
            }
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        c6a c6aVar = this.a;
        int measuredWidth = ((i3 - i) - c6aVar.getMeasuredWidth()) - an.M(16.0f);
        int M = an.M(72.0f);
        c6aVar.layout(measuredWidth, M, c6aVar.getMeasuredWidth() + measuredWidth, c6aVar.getMeasuredHeight() + M);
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
