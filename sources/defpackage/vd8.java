package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
public final class vd8 extends View {
    public final go H;
    public zr9 I;
    public float J;
    public float K;
    public l0c L;
    public Runnable M;
    public boolean N;
    public ud8 O;
    public final Paint a;
    public final Paint b;
    private Path c;
    public final hk3 d;
    public final RectF e;
    public boolean f;
    public boolean h;
    public float n;
    public float r;
    public long s;
    public boolean w;
    public final go x;
    public final go y;

    public vd8(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        this.c = new Path();
        this.e = new RectF();
        this.w = true;
        this.x = new go(this);
        this.y = new go(this);
        this.H = new go(this);
        this.L = new l0c(1.0f, 0.016773745f, -1);
        this.N = true;
        this.d = new hk3(context, new td8(this));
        paint2.setColor(-1);
        paint2.setShadowLayer(an.M(4.0f), 0.0f, an.M(2.0f), 1342177280);
        paint.setColor(1090519039);
        paint.setShadowLayer(an.M(3.0f), 0.0f, an.M(1.0f), 637534208);
    }

    public final void a(float f, float f2, float f3, Canvas canvas, boolean z) {
        if (z) {
            RectF rectF = an.P;
            rectF.set((f - f3) - an.M(6.0f), (f2 - f3) - an.M(6.0f), f + f3 + an.M(6.0f), f2 + f3 + an.M(6.0f));
            canvas.saveLayerAlpha(rectF, (int) (this.r * 255.0f), 31);
        }
        canvas.drawCircle(f, f2, f3, this.b);
        if (z) {
            canvas.restore();
        }
    }

    public final void b(float f, float f2) {
        this.J = f;
        this.K = f2;
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        long min = Math.min(16L, System.currentTimeMillis() - this.s);
        this.s = System.currentTimeMillis();
        ud8 ud8Var = this.O;
        if (ud8Var != null) {
            f = ud8Var.get();
        } else {
            f = this.L.c;
        }
        float f2 = this.x.f(false, f);
        float f3 = this.y.f(false, this.J);
        float f4 = this.H.f(false, this.K);
        boolean z = this.h;
        float f5 = this.n;
        if (z) {
            if (f5 != 1.0f) {
                this.n = qz6.A((float) min, 200.0f, f5, 1.0f);
                invalidate();
            }
        } else if (f5 != 0.0f) {
            this.n = xr1.v((float) min, 200.0f, f5, 0.0f);
            invalidate();
        }
        boolean z2 = this.f;
        float f6 = this.r;
        if (z2) {
            if (f6 != 1.0f) {
                this.r = qz6.A((float) min, 200.0f, f6, 1.0f);
                invalidate();
            }
        } else if (f6 != 0.0f) {
            this.r = xr1.v((float) min, 200.0f, f6, 0.0f);
            invalidate();
        }
        RectF rectF = this.e;
        float height = rectF.height();
        int M = an.M(16.0f);
        int M2 = an.M(3.0f);
        int M3 = an.M(3.0f);
        this.c.rewind();
        this.c.moveTo(0.0f, 0.0f);
        RectF rectF2 = an.P;
        int i = -M3;
        int i2 = -M;
        rectF2.set(an.Y1(this.r, i, i2), 0.0f, an.Y1(this.r, M3, M), an.Y1(this.r, M3, M) << 1);
        this.c.arcTo(rectF2, -90.0f, 90.0f);
        this.c.lineTo(an.Y1(this.r, M3, M2), height);
        rectF2.set(an.Y1(this.r, i, -M2), height - (M2 << 1), an.Y1(this.r, M3, M2), height);
        this.c.arcTo(rectF2, 0.0f, 180.0f);
        float f7 = M;
        this.c.lineTo(an.Y1(this.r, i, i2), f7);
        rectF2.set(an.Y1(this.r, i, i2), 0.0f, an.Y1(this.r, M3, M), M << 1);
        this.c.arcTo(rectF2, -180.0f, 90.0f);
        this.c.close();
        if (this.n != 0.0f) {
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.saveLayerAlpha(rectF2, (int) ((1.0f - this.n) * 255.0f), 31);
        }
        canvas.save();
        d93 d93Var = d93.f;
        canvas.translate(d93Var.getInterpolation(this.r) * an.M(32.0f), rectF.top);
        canvas.drawPath(this.c, this.a);
        canvas.restore();
        float f8 = (f2 - f3) / (f4 - f3);
        float f9 = M2 * 1.5f;
        a(d93Var.getInterpolation(this.r) * an.M(32.0f), x0h.a(kl4.z(1.0f, f8, rectF.height(), rectF.top), rectF.top + f7, rectF.bottom - Math.min(f9, f7)), an.V1(an.M(12.0f), an.V1(Math.min(f9, f7), f7, f8), this.r), canvas, false);
        if (this.N && this.r != 0.0f && this.w && this.I != null) {
            zr9 zr9Var = this.I;
            float f10 = zr9Var.c.g.a;
            a(getWidth() / 2.0f, getHeight() / 2.0f, zr9Var.getCurrentBrush().g() * w50.y(f10, 0.043945312f, f2, 0.00390625f * f10) * this.I.getCurrentBrush().f(), canvas, true);
        }
        if (this.n != 0.0f) {
            canvas.restore();
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int height = (int) (getHeight() * 0.3f);
        this.e.set(0.0f, (getHeight() - height) / 2.0f, an.M(32.0f), (getHeight() + height) / 2.0f);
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
        this.L.c = f;
        invalidate();
    }

    public void setColorSwatch(l0c l0cVar) {
        this.L = l0cVar;
        invalidate();
    }

    public void setDrawCenter(boolean z) {
        this.N = z;
        invalidate();
    }

    public void setOnUpdate(Runnable runnable) {
        this.M = runnable;
    }

    public void setRenderView(zr9 zr9Var) {
        this.I = zr9Var;
    }

    public void setShowPreview(boolean z) {
        this.w = z;
        invalidate();
    }

    public void setValueOverride(ud8 ud8Var) {
        this.O = ud8Var;
        invalidate();
    }

    public void setViewHidden(boolean z) {
        this.h = z;
        invalidate();
    }
}
