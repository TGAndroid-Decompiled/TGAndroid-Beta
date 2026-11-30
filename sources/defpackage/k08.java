package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
public final class k08 extends View {
    public final mm E;
    public ee9 F;
    public float G;
    public float H;
    public fkb I;
    public Runnable J;
    public boolean K;
    public j08 L;
    public final Paint a;
    public final Paint b;
    private Path c;
    public final bj4 d;
    public final RectF e;
    public boolean f;
    public boolean h;
    public float n;
    public float r;
    public long s;
    public boolean w;
    public final mm x;
    public final mm y;

    public k08(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        this.c = new Path();
        this.e = new RectF();
        this.w = true;
        this.x = new mm(this);
        this.y = new mm(this);
        this.E = new mm(this);
        this.I = new fkb(1.0f, 0.016773745f, -1);
        this.K = true;
        this.d = new bj4(context, new i08(this));
        paint2.setColor(-1);
        paint2.setShadowLayer(hl.M(4.0f), 0.0f, hl.M(2.0f), 1342177280);
        paint.setColor(1090519039);
        paint.setShadowLayer(hl.M(3.0f), 0.0f, hl.M(1.0f), 637534208);
    }

    public final void a(float f, float f2, float f3, Canvas canvas, boolean z) {
        if (z) {
            RectF rectF = hl.P;
            rectF.set((f - f3) - hl.M(6.0f), (f2 - f3) - hl.M(6.0f), f + f3 + hl.M(6.0f), f2 + f3 + hl.M(6.0f));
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
        j08 j08Var = this.L;
        if (j08Var != null) {
            f = j08Var.get();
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
                this.n = uv6.A((float) min, 200.0f, f2, 1.0f);
                invalidate();
            }
        } else if (f2 != 0.0f) {
            this.n = dp1.x((float) min, 200.0f, f2, 0.0f);
            invalidate();
        }
        boolean z2 = this.f;
        float f3 = this.r;
        if (z2) {
            if (f3 != 1.0f) {
                this.r = uv6.A((float) min, 200.0f, f3, 1.0f);
                invalidate();
            }
        } else if (f3 != 0.0f) {
            this.r = dp1.x((float) min, 200.0f, f3, 0.0f);
            invalidate();
        }
        RectF rectF = this.e;
        float height = rectF.height();
        int M = hl.M(16.0f);
        int M2 = hl.M(3.0f);
        int M3 = hl.M(3.0f);
        this.c.rewind();
        this.c.moveTo(0.0f, 0.0f);
        RectF rectF2 = hl.P;
        int i = -M3;
        int i2 = -M;
        rectF2.set(hl.V1(this.r, i, i2), 0.0f, hl.V1(this.r, M3, M), hl.V1(this.r, M3, M) << 1);
        this.c.arcTo(rectF2, -90.0f, 90.0f);
        this.c.lineTo(hl.V1(this.r, M3, M2), height);
        rectF2.set(hl.V1(this.r, i, -M2), height - (M2 << 1), hl.V1(this.r, M3, M2), height);
        this.c.arcTo(rectF2, 0.0f, 180.0f);
        float f4 = M;
        this.c.lineTo(hl.V1(this.r, i, i2), f4);
        rectF2.set(hl.V1(this.r, i, i2), 0.0f, hl.V1(this.r, M3, M), M << 1);
        this.c.arcTo(rectF2, -180.0f, 90.0f);
        this.c.close();
        if (this.n != 0.0f) {
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.saveLayerAlpha(rectF2, (int) ((1.0f - this.n) * 255.0f), 31);
        }
        canvas.save();
        v43 v43Var = v43.f;
        canvas.translate(v43Var.getInterpolation(this.r) * hl.M(32.0f), rectF.top);
        canvas.drawPath(this.c, this.a);
        canvas.restore();
        float f5 = (e - e2) / (e3 - e2);
        float f6 = M2 * 1.5f;
        a(v43Var.getInterpolation(this.r) * hl.M(32.0f), xxe.a(se4.A(1.0f, f5, rectF.height(), rectF.top), rectF.top + f4, rectF.bottom - Math.min(f6, f4)), hl.S1(hl.M(12.0f), hl.S1(Math.min(f6, f4), f4, f5), this.r), canvas, false);
        if (this.K && this.r != 0.0f && this.w && this.F != null) {
            ee9 ee9Var = this.F;
            float f7 = ee9Var.c.g.a;
            a(getWidth() / 2.0f, getHeight() / 2.0f, ee9Var.getCurrentBrush().g() * b00.x(f7, 0.043945312f, e, 0.00390625f * f7) * this.F.getCurrentBrush().f(), canvas, true);
        }
        if (this.n != 0.0f) {
            canvas.restore();
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int height = (int) (getHeight() * 0.3f);
        this.e.set(0.0f, (getHeight() - height) / 2.0f, hl.M(32.0f), (getHeight() + height) / 2.0f);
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

    public void setColorSwatch(fkb fkbVar) {
        this.I = fkbVar;
        invalidate();
    }

    public void setDrawCenter(boolean z) {
        this.K = z;
        invalidate();
    }

    public void setOnUpdate(Runnable runnable) {
        this.J = runnable;
    }

    public void setRenderView(ee9 ee9Var) {
        this.F = ee9Var;
    }

    public void setShowPreview(boolean z) {
        this.w = z;
        invalidate();
    }

    public void setValueOverride(j08 j08Var) {
        this.L = j08Var;
        invalidate();
    }

    public void setViewHidden(boolean z) {
        this.h = z;
        invalidate();
    }
}
