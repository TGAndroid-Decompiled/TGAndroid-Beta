package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
public final class e28 extends View {
    public final tm E;
    public yf9 F;
    public float G;
    public float H;
    public dmb I;
    public Runnable J;
    public boolean K;
    public d28 L;
    public final Paint a;
    public final Paint b;
    private Path c;
    public final nz3 d;
    public final RectF e;
    public boolean f;
    public boolean h;
    public float n;
    public float r;
    public long s;
    public boolean w;
    public final tm x;
    public final tm y;

    public e28(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        this.c = new Path();
        this.e = new RectF();
        this.w = true;
        this.x = new tm(this);
        this.y = new tm(this);
        this.E = new tm(this);
        this.I = new dmb(1.0f, 0.016773745f, -1);
        this.K = true;
        this.d = new nz3(context, new c28(this));
        paint2.setColor(-1);
        paint2.setShadowLayer(ol.M(4.0f), 0.0f, ol.M(2.0f), 1342177280);
        paint.setColor(1090519039);
        paint.setShadowLayer(ol.M(3.0f), 0.0f, ol.M(1.0f), 637534208);
    }

    public final void a(float f, float f2, float f3, Canvas canvas, boolean z) {
        if (z) {
            RectF rectF = ol.P;
            rectF.set((f - f3) - ol.M(6.0f), (f2 - f3) - ol.M(6.0f), f + f3 + ol.M(6.0f), f2 + f3 + ol.M(6.0f));
            canvas.saveLayerAlpha(rectF, (int) (this.r * 255.0f), 31);
        }
        canvas.drawCircle(f, f2, f3, this.b);
        if (z) {
            canvas.restore();
        }
    }

    public final void b(float f, float f2) {
        this.G = f;
        this.H = f2;
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        long min = Math.min(16L, System.currentTimeMillis() - this.s);
        this.s = System.currentTimeMillis();
        d28 d28Var = this.L;
        if (d28Var != null) {
            f = d28Var.get();
        } else {
            f = this.I.c;
        }
        float e = this.x.e(false, f);
        float e2 = this.y.e(false, this.G);
        float e3 = this.E.e(false, this.H);
        boolean z = this.h;
        float f2 = this.n;
        if (z) {
            if (f2 != 1.0f) {
                this.n = my6.z((float) min, 200.0f, f2, 1.0f);
                invalidate();
            }
        } else if (f2 != 0.0f) {
            this.n = cq1.x((float) min, 200.0f, f2, 0.0f);
            invalidate();
        }
        boolean z2 = this.f;
        float f3 = this.r;
        if (z2) {
            if (f3 != 1.0f) {
                this.r = my6.z((float) min, 200.0f, f3, 1.0f);
                invalidate();
            }
        } else if (f3 != 0.0f) {
            this.r = cq1.x((float) min, 200.0f, f3, 0.0f);
            invalidate();
        }
        RectF rectF = this.e;
        float height = rectF.height();
        int M = ol.M(16.0f);
        int M2 = ol.M(3.0f);
        int M3 = ol.M(3.0f);
        this.c.rewind();
        this.c.moveTo(0.0f, 0.0f);
        RectF rectF2 = ol.P;
        int i = -M3;
        int i2 = -M;
        rectF2.set(ol.V1(this.r, i, i2), 0.0f, ol.V1(this.r, M3, M), ol.V1(this.r, M3, M) << 1);
        this.c.arcTo(rectF2, -90.0f, 90.0f);
        this.c.lineTo(ol.V1(this.r, M3, M2), height);
        rectF2.set(ol.V1(this.r, i, -M2), height - (M2 << 1), ol.V1(this.r, M3, M2), height);
        this.c.arcTo(rectF2, 0.0f, 180.0f);
        float f4 = M;
        this.c.lineTo(ol.V1(this.r, i, i2), f4);
        rectF2.set(ol.V1(this.r, i, i2), 0.0f, ol.V1(this.r, M3, M), M << 1);
        this.c.arcTo(rectF2, -180.0f, 90.0f);
        this.c.close();
        if (this.n != 0.0f) {
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.saveLayerAlpha(rectF2, (int) ((1.0f - this.n) * 255.0f), 31);
        }
        canvas.save();
        j63 j63Var = j63.f;
        canvas.translate(j63Var.getInterpolation(this.r) * ol.M(32.0f), rectF.top);
        canvas.drawPath(this.c, this.a);
        canvas.restore();
        float f5 = (e - e2) / (e3 - e2);
        float f6 = M2 * 1.5f;
        a(j63Var.getInterpolation(this.r) * ol.M(32.0f), yze.a(ig4.A(1.0f, f5, rectF.height(), rectF.top), rectF.top + f4, rectF.bottom - Math.min(f6, f4)), ol.S1(ol.M(12.0f), ol.S1(Math.min(f6, f4), f4, f5), this.r), canvas, false);
        if (this.K && this.r != 0.0f && this.w && this.F != null) {
            yf9 yf9Var = this.F;
            float f7 = yf9Var.c.g.a;
            a(getWidth() / 2.0f, getHeight() / 2.0f, yf9Var.getCurrentBrush().g() * z00.x(f7, 0.043945312f, e, 0.00390625f * f7) * this.F.getCurrentBrush().f(), canvas, true);
        }
        if (this.n != 0.0f) {
            canvas.restore();
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int height = (int) (getHeight() * 0.3f);
        this.e.set(0.0f, (getHeight() - height) / 2.0f, ol.M(32.0f), (getHeight() + height) / 2.0f);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean onTouchEvent = ((GestureDetector) this.d.b).onTouchEvent(motionEvent);
        if (motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3) {
            return onTouchEvent;
        }
        this.f = false;
        invalidate();
        return onTouchEvent;
    }

    public void setBrushWeight(float f) {
        this.I.c = f;
        invalidate();
    }

    public void setColorSwatch(dmb dmbVar) {
        this.I = dmbVar;
        invalidate();
    }

    public void setDrawCenter(boolean z) {
        this.K = z;
        invalidate();
    }

    public void setOnUpdate(Runnable runnable) {
        this.J = runnable;
    }

    public void setRenderView(yf9 yf9Var) {
        this.F = yf9Var;
    }

    public void setShowPreview(boolean z) {
        this.w = z;
        invalidate();
    }

    public void setValueOverride(d28 d28Var) {
        this.L = d28Var;
        invalidate();
    }

    public void setViewHidden(boolean z) {
        this.h = z;
        invalidate();
    }
}
