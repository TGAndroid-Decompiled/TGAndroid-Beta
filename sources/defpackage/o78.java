package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
public final class o78 extends View {
    public final gn E;
    public ml9 F;
    public float G;
    public float H;
    public vsb I;
    public Runnable J;
    public boolean K;
    public n78 L;
    public final Paint a;
    public final Paint b;
    private Path c;
    public final pr4 d;
    public final RectF e;
    public boolean f;
    public boolean h;
    public float n;
    public float r;
    public long s;
    public boolean w;
    public final gn x;
    public final gn y;

    public o78(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        this.c = new Path();
        this.e = new RectF();
        this.w = true;
        this.x = new gn(this);
        this.y = new gn(this);
        this.E = new gn(this);
        this.I = new vsb(1.0f, 0.016773745f, -1);
        this.K = true;
        this.d = new pr4(context, new m78(this));
        paint2.setColor(-1);
        paint2.setShadowLayer(bm.M(4.0f), 0.0f, bm.M(2.0f), 1342177280);
        paint.setColor(1090519039);
        paint.setShadowLayer(bm.M(3.0f), 0.0f, bm.M(1.0f), 637534208);
    }

    public final void a(float f, float f2, float f3, Canvas canvas, boolean z) {
        if (z) {
            RectF rectF = bm.P;
            rectF.set((f - f3) - bm.M(6.0f), (f2 - f3) - bm.M(6.0f), f + f3 + bm.M(6.0f), f2 + f3 + bm.M(6.0f));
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
        n78 n78Var = this.L;
        if (n78Var != null) {
            f = n78Var.get();
        } else {
            f = this.I.c;
        }
        float f2 = this.x.f(false, f);
        float f3 = this.y.f(false, this.G);
        float f4 = this.E.f(false, this.H);
        boolean z = this.h;
        float f5 = this.n;
        if (z) {
            if (f5 != 1.0f) {
                this.n = j47.w((float) min, 200.0f, f5, 1.0f);
                invalidate();
            }
        } else if (f5 != 0.0f) {
            this.n = xr1.w((float) min, 200.0f, f5, 0.0f);
            invalidate();
        }
        boolean z2 = this.f;
        float f6 = this.r;
        if (z2) {
            if (f6 != 1.0f) {
                this.r = j47.w((float) min, 200.0f, f6, 1.0f);
                invalidate();
            }
        } else if (f6 != 0.0f) {
            this.r = xr1.w((float) min, 200.0f, f6, 0.0f);
            invalidate();
        }
        RectF rectF = this.e;
        float height = rectF.height();
        int M = bm.M(16.0f);
        int M2 = bm.M(3.0f);
        int M3 = bm.M(3.0f);
        this.c.rewind();
        this.c.moveTo(0.0f, 0.0f);
        RectF rectF2 = bm.P;
        int i = -M3;
        int i2 = -M;
        rectF2.set(bm.Y1(this.r, i, i2), 0.0f, bm.Y1(this.r, M3, M), bm.Y1(this.r, M3, M) << 1);
        this.c.arcTo(rectF2, -90.0f, 90.0f);
        this.c.lineTo(bm.Y1(this.r, M3, M2), height);
        rectF2.set(bm.Y1(this.r, i, -M2), height - (M2 << 1), bm.Y1(this.r, M3, M2), height);
        this.c.arcTo(rectF2, 0.0f, 180.0f);
        float f7 = M;
        this.c.lineTo(bm.Y1(this.r, i, i2), f7);
        rectF2.set(bm.Y1(this.r, i, i2), 0.0f, bm.Y1(this.r, M3, M), M << 1);
        this.c.arcTo(rectF2, -180.0f, 90.0f);
        this.c.close();
        if (this.n != 0.0f) {
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.saveLayerAlpha(rectF2, (int) ((1.0f - this.n) * 255.0f), 31);
        }
        canvas.save();
        a73 a73Var = a73.f;
        canvas.translate(a73Var.getInterpolation(this.r) * bm.M(32.0f), rectF.top);
        canvas.drawPath(this.c, this.a);
        canvas.restore();
        float f8 = (f2 - f3) / (f4 - f3);
        float f9 = M2 * 1.5f;
        a(a73Var.getInterpolation(this.r) * bm.M(32.0f), t7f.a(ho4.z(1.0f, f8, rectF.height(), rectF.top), rectF.top + f7, rectF.bottom - Math.min(f9, f7)), bm.V1(bm.M(12.0f), bm.V1(Math.min(f9, f7), f7, f8), this.r), canvas, false);
        if (this.K && this.r != 0.0f && this.w && this.F != null) {
            ml9 ml9Var = this.F;
            float f10 = ml9Var.c.g.a;
            a(getWidth() / 2.0f, getHeight() / 2.0f, ml9Var.getCurrentBrush().g() * o40.y(f10, 0.043945312f, f2, 0.00390625f * f10) * this.F.getCurrentBrush().f(), canvas, true);
        }
        if (this.n != 0.0f) {
            canvas.restore();
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int height = (int) (getHeight() * 0.3f);
        this.e.set(0.0f, (getHeight() - height) / 2.0f, bm.M(32.0f), (getHeight() + height) / 2.0f);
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

    public void setColorSwatch(vsb vsbVar) {
        this.I = vsbVar;
        invalidate();
    }

    public void setDrawCenter(boolean z) {
        this.K = z;
        invalidate();
    }

    public void setOnUpdate(Runnable runnable) {
        this.J = runnable;
    }

    public void setRenderView(ml9 ml9Var) {
        this.F = ml9Var;
    }

    public void setShowPreview(boolean z) {
        this.w = z;
        invalidate();
    }

    public void setValueOverride(n78 n78Var) {
        this.L = n78Var;
        invalidate();
    }

    public void setViewHidden(boolean z) {
        this.h = z;
        invalidate();
    }
}
